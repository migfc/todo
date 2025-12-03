package com.miguel.todo.service;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Service
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("Todo API")
                        .description("API for managing todo items")
                        .version("1.0"));
    }
}
