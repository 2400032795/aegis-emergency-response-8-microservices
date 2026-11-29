package com.aegis.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator aegisRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r.path("/api/auth/**").uri("lb://auth-service"))
                .route("incident-service", r -> r.path("/api/incidents/**").uri("lb://incident-service"))
                .route("resource-service", r -> r.path("/api/resources/**").uri("lb://resource-service"))
                .route("response-service", r -> r.path("/api/responses/**").uri("lb://response-service"))
                .route("notification-service", r -> r.path("/api/notifications/**").uri("lb://notification-service"))
                .route("location-service", r -> r.path("/api/locations/**").uri("lb://location-service"))
                .build();
    }
}
