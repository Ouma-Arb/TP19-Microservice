package com.example.tp_19_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Tp19GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp19GatewayApplication.class, args);
    }

    @Bean
    DiscoveryClientRouteDefinitionLocator routesDynamique(
            ReactiveDiscoveryClient rdc, DiscoveryLocatorProperties dlp) {
        return new DiscoveryClientRouteDefinitionLocator(rdc, dlp);
    }

    @Bean
    RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
            // Routes pour SERVICE-CLIENT
            .route("r1", r -> r.path("/clients/**")
                .uri("lb://SERVICE-CLIENT"))
            .route("r2", r -> r.path("/client/**")
                .uri("lb://SERVICE-CLIENT"))
            .route("r3", r -> r.path("/service-client/**")
                .uri("lb://SERVICE-CLIENT"))
            // Routes pour SERVICE-VOITURE
            .route("r4", r -> r.path("/voitures/**")
                .uri("lb://SERVICE-VOITURE"))
            .route("r5", r -> r.path("/voiture/**")
                .uri("lb://SERVICE-VOITURE"))
            .route("r6", r -> r.path("/service-voiture/**")
                .uri("lb://SERVICE-VOITURE"))
            .build();
    }

}
