package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI atletikOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Atletik Fitness Club API")
                        .description("RESTful API для системи управління фітнес-клубом 'Atletik'. Курсовий проєкт.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Розробник: Олексій")
                                .email("aleksey@example.com")));
    }
}