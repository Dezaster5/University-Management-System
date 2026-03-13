package com.university.managementsystem.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI universityManagementOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("University Management System API")
                        .version("1.0.0")
                        .description("A polished midterm-ready REST API for managing students, profiles, courses, and lessons.")
                        .contact(new Contact()
                                .name("University Management System")
                                .email("support@university.local"))
                        .license(new License()
                                .name("Educational Demo")));
    }
}
