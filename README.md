# Correios API

API REST de operações postais desenvolvida com **Spring Boot 3**, **Java 21**, JPA, Flyway e H2. O projeto inicia com uma base local persistente, migrações versionadas e dados demonstrativos.

## Iniciar

Pré-requisito: JDK 21 e Maven 3.9 ou superior.

```bash
mvn spring-boot:run
```

Abra `http://localhost:8080/` para a central visual e rastreie o objeto de demonstração `BR123456789SP`. O console H2 está em `http://localhost:8080/h2-console`; use a JDBC URL definida em `application.yml`, usuário `sa` e senha vazia.

Na primeira inicialização, Flyway cria o esquema base e os recursos de coleta/última milha (`V1` e `V3`) e carrega dados demonstrativos (`V2` e `V4`). O banco é salvo em `./data/correios.*`. Para reiniciar uma base limpa, pare a aplicação e remova somente o diretório `data/`; as migrações serão aplicadas novamente na próxima execução.

## Swagger / OpenAPI

Após iniciar a aplicação, abra **http://localhost:8080/swagger-ui.html**. A interface Swagger lista todos os endpoints, seus contratos de requisição/resposta e permite executá-los pelo botão **Try it out**, sem necessidade de frontend.

O documento OpenAPI em JSON também está disponível em **http://localhost:8080/v3/api-docs**, para importação em clientes compatíveis.

## Operação e integridade

- A verificação de disponibilidade está em **http://localhost:8080/actuator/health** e os metadados da aplicação em `/actuator/info`.
- O status da encomenda respeita o fluxo `POSTED → IN_TRANSIT → OUT_FOR_DELIVERY → DELIVERED`, com alternativas de devolução ou cancelamento quando aplicáveis. Cada alteração gera um evento de rastreio.
- Eventos são ordenados por data e identificador; o primeiro evento é obrigatoriamente `POSTED`. A API rejeita transições impossíveis e eventos retroativos, preservando um histórico consistente.
- Solicitações de coleta usam o fluxo `REQUESTED → SCHEDULED → COLLECTED`, podendo ser canceladas antes da coleta. O endereço de coleta deve pertencer ao cliente e a agência precisa estar ativa.
- Uma tentativa de entrega com resultado `DELIVERED` ou `LOCKER_COLLECTED` só é aceita quando a remessa está `OUT_FOR_DELIVERY`; ela cria automaticamente o evento final de rastreio e conclui a remessa.
- As restrições de banco, validação HTTP e respostas `ProblemDetail` cobrem dados obrigatórios, formatos, unicidade, referências e conflitos de remoção.

## Recursos e CRUDs

Cada recurso possui `GET /api/recurso`, `GET /api/recurso/{id}`, `POST /api/recurso`, `PUT /api/recurso/{id}` e `DELETE /api/recurso/{id}`:

| Recurso | Endpoint | Finalidade |
|---|---|---|
| Clientes | `/api/customers` | Cadastro de pessoas remetentes/destinatárias |
| Endereços | `/api/addresses` | Endereços vinculados ou avulsos |
| Agências | `/api/branches` | Unidades postais |
| Funcionários | `/api/employees` | Equipe por agência |
| Tipos de serviço | `/api/service-types` | Serviços, preço e prazo |
| Encomendas | `/api/shipments` | Objetos postais e situação |
| Eventos de rastreio | `/api/tracking-events` | Histórico de movimentações |
| Solicitações de coleta | `/api/pickup-requests` | Agendamento, coleta e cancelamento |
| Tentativas de entrega | `/api/delivery-attempts` | Ocorrências de última milha e comprovação |

Também há consulta pública de rastreio: `GET /api/shipments/tracking/{codigo}`.

### Operação, busca e precificação

- `GET /api/shipments?trackingCode=BR123&status=IN_TRANSIT` filtra a fila de encomendas por código parcial e/ou status.
- `GET /api/pickup-requests?status=SCHEDULED` consulta a agenda de coletas.
- `GET /api/delivery-attempts?shipmentId=1` apresenta as tentativas de uma encomenda.
- `GET /api/operations/dashboard` retorna totais operacionais, incluindo distribuição por status, coletas agendadas e unidades ativas.
- `POST /api/quotes` simula preço e prazo de postagem, discriminando tarifa-base, peso, seguro declarado e confirmação de entrega.

### Exemplo: calcular tarifa e prazo

```bash
curl -X POST http://localhost:8080/api/quotes \
  -H 'Content-Type: application/json' \
  -d '{
    "serviceTypeId": 1,
    "originPostalCode": "01001-000",
    "destinationPostalCode": "20040-020",
    "weightGrams": 750,
    "declaredValue": 150.00,
    "insurance": true,
    "deliveryConfirmation": true
  }'
```

### Exemplo: agendar coleta

```bash
curl -X POST http://localhost:8080/api/pickup-requests \
  -H 'Content-Type: application/json' \
  -d '{
    "customerId": 1,
    "addressId": 1,
    "branchId": 1,
    "scheduledDate": "2027-01-15",
    "timeWindow": "08:00-12:00",
    "packageCount": 2,
    "estimatedWeightGrams": 1200,
    "notes": "Retirar na portaria."
  }'
```

### Exemplo: cadastrar uma encomenda

Os identificadores `1` e `2` abaixo existem nos dados demonstrativos.

```bash
curl -X POST http://localhost:8080/api/shipments \
  -H 'Content-Type: application/json' \
  -d '{
    "trackingCode": "BR987654321SP",
    "senderAddressId": 1,
    "recipientAddressId": 2,
    "serviceTypeId": 1,
    "originBranchId": 1,
    "destinationBranchId": 2,
    "status": "POSTED",
    "declaredValue": 85.50,
    "weightGrams": 320,
    "expectedDeliveryDate": "2026-12-31"
  }'
```

### Exemplo: registrar uma movimentação

```bash
curl -X POST http://localhost:8080/api/tracking-events \
  -H 'Content-Type: application/json' \
  -d '{
    "shipmentId": 1,
    "status": "OUT_FOR_DELIVERY",
    "location": "Rio de Janeiro/RJ",
    "description": "Objeto saiu para entrega ao destinatário.",
    "occurredAt": "2026-01-15T09:30:00"
  }'
```

As entradas são validadas e retornam `400` quando inválidas, `404` para recursos inexistentes e `409` quando uma exclusão ou alteração viola unicidade/relacionamentos. Datas de auditoria (`createdAt` e `updatedAt`) são preenchidas centralmente por callbacks JPA.