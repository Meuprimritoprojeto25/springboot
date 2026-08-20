INSERT INTO customers (full_name, document, email, phone, active, created_at, updated_at)
VALUES ('Ana Silva', '12345678901', 'ana.silva@example.com', '+55 11 99999-1001', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       ('João Souza', '98765432100', 'joao.souza@example.com', '+55 21 98888-2002', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO postal_branches (code, name, postal_code, street, number, neighborhood, city, state, active, created_at, updated_at)
VALUES ('AC-SP-001', 'Agência Central São Paulo', '01001-000', 'Praça da Sé', '1', 'Sé', 'São Paulo', 'SP', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       ('AC-RJ-001', 'Agência Central Rio de Janeiro', '20040-020', 'Avenida Rio Branco', '156', 'Centro', 'Rio de Janeiro', 'RJ', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO service_types (code, name, description, base_price, estimated_business_days, active, created_at, updated_at)
VALUES ('SEDEX', 'SEDEX', 'Entrega expressa com rastreamento.', 18.50, 2, TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       ('PAC', 'PAC', 'Encomenda econômica com rastreamento.', 12.00, 7, TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO addresses (customer_id, recipient_name, street, number, complement, neighborhood, city, state, postal_code, country, created_at, updated_at)
VALUES (1, 'Ana Silva', 'Rua das Flores', '123', 'Apto 42', 'Jardins', 'São Paulo', 'SP', '01420-001', 'Brasil', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (2, 'João Souza', 'Rua do Ouvidor', '55', NULL, 'Centro', 'Rio de Janeiro', 'RJ', '20040-030', 'Brasil', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO employees (branch_id, registration, full_name, email, role, active, created_at, updated_at)
VALUES (1, 'MAT-1001', 'Marina Costa', 'marina.costa@correios.local', 'ATTENDANT', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (2, 'MAT-2001', 'Carlos Lima', 'carlos.lima@correios.local', 'DELIVERY_PERSON', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO shipments (tracking_code, sender_address_id, recipient_address_id, service_type_id, origin_branch_id, destination_branch_id, status, declared_value, weight_grams, posted_at, expected_delivery_date, delivered_at, created_at, updated_at)
VALUES ('BR123456789SP', 1, 2, 1, 1, 2, 'IN_TRANSIT', 150.00, 750, CURRENT_TIMESTAMP, CURRENT_DATE + 2, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO tracking_events (shipment_id, status, location, description, occurred_at, created_at, updated_at)
VALUES (1, 'POSTED', 'São Paulo/SP', 'Objeto postado na agência de origem.', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (1, 'IN_TRANSIT', 'São Paulo/SP', 'Objeto encaminhado para a unidade de tratamento.', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);