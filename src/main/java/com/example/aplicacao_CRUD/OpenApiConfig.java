package com.example.aplicacao_CRUD;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Aplicação CRUD - Clientes & Pedidos para CP04 de DevOps ")
                        .description("Exemplo de aplicação Spring Boot com Azure SQL")
                        .version("1.0"));
    }
}
