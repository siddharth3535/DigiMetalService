package com.dhani.digimetal.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("DigiMetalService API")
                        .version("1.1.0")
                        .description("Professional API for Dhani Wallet integration with Digital Metal providers (Augmont/SafeGold).")
                        .contact(new Contact()
                                .name("Dhani Digital Metal Team")
                                .email("support-digimetal@dhani.com")));
    }
}
