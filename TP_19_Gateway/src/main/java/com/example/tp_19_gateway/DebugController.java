package com.example.tp_19_gateway;

import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class DebugController {

    private final DiscoveryClient discoveryClient;
    private final RouteLocator routeLocator;

    public DebugController(DiscoveryClient discoveryClient, RouteLocator routeLocator) {
        this.discoveryClient = discoveryClient;
        this.routeLocator = routeLocator;
    }

    @GetMapping("/debug/services")
    public List<String> getServices() {
        return discoveryClient.getServices();
    }

    @GetMapping("/debug/routes")
    public Flux<Map<String, Object>> getRoutes() {
        return routeLocator.getRoutes()
            .map(route -> Map.of(
                "id", route.getId(),
                "uri", route.getUri().toString(),
                "order", route.getOrder()
            ));
    }
}

