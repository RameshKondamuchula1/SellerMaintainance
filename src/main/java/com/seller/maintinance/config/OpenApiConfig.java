package com.seller.maintinance.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI sellerMaintenanceOpenApi(@Value("${server.port:8081}") int serverPort) {
        return new OpenAPI()
                .info(new Info()
                        .title("Seller Maintenance API")
                        .description("""
                                REST APIs for online sellers to query multi-platform product order reports.
                                Supports dynamic search by product, platform, delivery status, payment status,
                                and inclusive order date range with pagination.""")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Seller Maintenance Team")
                                .email("support@seller-maintenance.local")))
                .servers(List.of(new Server()
                        .url("http://localhost:" + serverPort)
                        .description("Local server")));
    }
}
