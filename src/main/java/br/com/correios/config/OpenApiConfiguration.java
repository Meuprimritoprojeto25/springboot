package br.com.correios.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Metadados exibidos pela interface Swagger UI e pelo documento OpenAPI.
 */
@Configuration
public class OpenApiConfiguration {

    @Bean
    OpenAPI correiosOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Correios API")
                        .version("v1")
                        .description("""
                                API para operação postal: cadastros, agências, serviços,
                                encomendas e rastreamento. Use o botão "Try it out" para
                                executar as requisições diretamente nesta documentação.
                                """)
                        .contact(new Contact().name("Correios API"))
                        .license(new License().name("Uso interno")));
    }
}