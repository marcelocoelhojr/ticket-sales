package com.marcelo.ticketsales.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class HealthCheckController {

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
                "status", "UP 5",
                "timestamp", LocalDateTime.now().toString(),
                "service", "ticket-sales"
        );
    }
}