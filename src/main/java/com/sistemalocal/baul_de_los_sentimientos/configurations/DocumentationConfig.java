package com.sistemalocal.baul_de_los_sentimientos.configurations;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DocumentationConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Baúl de los Sentimientos API")
                        .version("1.0.0")
                        .description("API para la gestión de usuarios y sentimientos")
                        .contact(new Contact()
                                .name("Mateo Duque")
                                .email("duquelaboral123@gmail.com")
                        )
                );
    }
}

