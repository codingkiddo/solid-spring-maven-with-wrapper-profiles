package com.example.solid.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(title = "Solid Payments API", version = "1.0.0", description = "SOLID-principled payment demo"),
    servers = { @Server(url = "/", description = "Default Server") }
)
public class OpenApiConfig { }
