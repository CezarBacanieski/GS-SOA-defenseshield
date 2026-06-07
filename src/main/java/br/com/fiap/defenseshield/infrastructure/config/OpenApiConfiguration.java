package br.com.fiap.defenseshield.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfiguration {

    @Bean
    OpenAPI defenseShieldOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("DefenseShield Orbital Intelligence API")
                        .version("1.0.0")
                        .description("API REST da Global Solution 2026.1 - SOA para cadastro, consulta, processamento e analise de alertas de risco com integracao REST -> SOAP.")
                        .contact(new Contact()
                                .name("FIAP - DefenseShield Team")))
                .servers(List.of(new Server()
                        .url("http://localhost:8080")
                        .description("Ambiente local")));
    }
}
