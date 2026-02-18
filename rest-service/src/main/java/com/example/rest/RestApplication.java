package com.example.rest;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Aplicación principal REST API con Spring Boot
 */
@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "Personas REST API",
        version = "1.0.0",
        description = "API REST para gestión de personas - Ejemplo educativo de Web Services",
        contact = @Contact(
            name = "Soporte API",
            email = "soporte@example.com"
        ),
        license = @License(
            name = "MIT License",
            url = "https://opensource.org/licenses/MIT"
        )
    )
)
public class RestApplication {

    public static void main(String[] args) {
        System.out.println("=== Iniciando REST API Server ===");
        SpringApplication.run(RestApplication.class, args);
    }
}