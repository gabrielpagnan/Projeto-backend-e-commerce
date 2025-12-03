package ecomercespringboot.ecomercespringboot.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info =
                @Info(
                        title = "E-commerce API",
                        description =
                                "API REST para cadastro de produtos, clientes, pedidos, pagamentos e enderecos.",
                        version = "v1",
                        contact = @Contact(name = "Equipe E-commerce", email = "suporte@ecommerce.local")),
        servers = {@Server(url = "http://localhost:8080", description = "Ambiente local")})
public class OpenApiConfig {
    // Configuracao central do Swagger/OpenAPI
}
