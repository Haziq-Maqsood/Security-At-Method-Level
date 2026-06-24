package com.hm.haziq.week6.SpringSecurity.SecuredApp.Config;

import io.swagger.v3.oas.models.OpenAPI;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;


@Configuration
public class AppConfig {

    @Bean
    public ModelMapper getModelMapper() {
        return new ModelMapper();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                // Use fully qualified name for Server
                .addServersItem(new io.swagger.v3.oas.models.servers.Server().url("/").description("Current host"))
                // Use fully qualified name for Info
                .info(new io.swagger.v3.oas.models.info.Info()
                        .title("Production Ready Features API")
                        .description("API Documentation for Production Ready Features")
                        .version("1.0.0"))
                // Use fully qualified name for SecurityRequirement
                .addSecurityItem(new io.swagger.v3.oas.models.security.SecurityRequirement().addList("Bearer Authentication"))
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes("Bearer Authentication", new io.swagger.v3.oas.models.security.SecurityScheme()
                                .type(io.swagger.v3.oas.models.security.SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}
