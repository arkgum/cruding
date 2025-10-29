package com.example.booklibrary.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Book Library API")
                        .version("1.0.0")
                        .description("REST API для управления авторами и книгами\n\n" +
                                "Функциональность:\n" +
                                "- CRUD операции для авторов\n" +
                                "- CRUD операции для книг\n" +
                                "- Поиск по различным критериям\n" +
                                "- Валидация данных\n" +
                                "- Обработка ошибок")
                        .contact(new Contact()
                                .name("API Support")
                                .email("support@booklibrary.com")
                                .url("https://github.com/yourusername/book-library"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .addServersItem(new Server()
                        .url("http://localhost:8080")
                        .description("Development server"))
                .addServersItem(new Server()
                        .url("https://api.booklibrary.com")
                        .description("Production server"));
    }
}
