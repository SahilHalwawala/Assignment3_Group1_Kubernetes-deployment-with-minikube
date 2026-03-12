package com.example.orderservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class OrderController {

    @Value("${APP_ENV:local}")
    private String appEnv;

    @Value("${APP_VERSION:v1}")
    private String appVersion;

    @Value("${PRODUCT_SERVICE_URL:http://product-service:8080}")
    private String productServiceUrl;

    @GetMapping("/orders")
    public Map<String, Object> getOrders() {
        return Map.of(
                "service", "order-service",
                "environment", appEnv,
                "version", appVersion,
                "productServiceUrl", productServiceUrl,
                "orders", List.of(
                        Map.of("orderId", 101, "product", "Laptop",  "qty", 2, "total", 1999.98),
                        Map.of("orderId", 102, "product", "Phone",   "qty", 1, "total", 499.99),
                        Map.of("orderId", 103, "product", "Tablet",  "qty", 3, "total", 1049.97)
                )
        );
    }

    @GetMapping("/version")
    public Map<String, String> getVersion() {
        return Map.of(
                "version", "v1",
                "message", "Order Service - Version 1 is running"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "order-service");
    }
}