package com.burhan.anomalyorderapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Anomaly Order Detection API")
                        .description("API for detecting anomalies in order patterns and user behaviors")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Burhan")
                                .email("burhan.kvk58@gmail.com"))
                );
    }
} 