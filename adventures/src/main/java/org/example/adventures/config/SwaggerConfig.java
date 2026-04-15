package org.example.adventures.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI adventuresOpenAPI() {
        return new OpenAPI().info(new Info().title("Adventures API").description("API za upravljanje avanturistickim turama, terminima, opremom i recenzijama").version("1.0.0"));
    }
}