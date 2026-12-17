package com.belgrano.spartacusgym.config;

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
                        .title("Spartacus GYM API")
                        .version("1.0")
                        .description("API REST para gestión de planes y miembros de Spartacus GYM"));
    }
}