package com.example.calculator.config;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info=@Info(
                title = "Spring Boot Calculator API",
                version="1.0.0",
                description = "A RESTful Calculator API built with Spring Boot showcasing layered architecture, DTO pattern, Bean Validation, global exception handling, custom exceptions, ResponseEntity, and Swagger/OpenAPI documentation."

        )
)
public class openApiConfig {

}
