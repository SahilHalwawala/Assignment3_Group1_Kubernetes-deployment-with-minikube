package com.example.productservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class ProductController {

    @Value("${APP_ENV:local}")
    private String appEnv;

    @Value("${APP_VERSION:v1}")
    private String appVersion;

    @GetMapping("/products")
    public Map<String, Object> getProducts() {
        return Map.of(
            "service", "product-service",
            "environment", appEnv,
            "version", appVersion,
            "products", List.of(
                Map.of("id", 1, "name", "Laptop", "price", 999.99),
                Map.of("id", 2, "name", "Phone",  "price", 499.99),
                Map.of("id", 3, "name", "Tablet", "price", 349.99)
            )
        );
    }

    @GetMapping("/version")
    public Map<String, String> getVersion() {
        return Map.of(
            "version", "v1",
            "message", "Product Service - Version 1 is running"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "product-service");
    }
}
