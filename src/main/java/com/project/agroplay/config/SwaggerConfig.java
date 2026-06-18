package com.project.agroplay.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Agroplay API")
                        .description("API REST para gerenciamento de cadastros agrícolas — Produtores, Propriedades e Laboratórios.")
                        .version("1.0.0"));
    }
}
