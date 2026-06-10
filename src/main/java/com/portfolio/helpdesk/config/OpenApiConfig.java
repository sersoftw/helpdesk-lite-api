package com.portfolio.helpdesk.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI helpdeskOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("HelpDesk Lite API")
                        .version("1.0.0")
                        .description("API REST para gestionar incidencias tecnicas en un entorno empresarial.")
                        .contact(new Contact()
                                .name("Portfolio DAM")
                                .email("tu-email@ejemplo.com"))
                        .license(new License()
                                .name("MIT")));
    }
}
