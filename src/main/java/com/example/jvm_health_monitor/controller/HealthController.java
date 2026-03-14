package com.example.jvm_health_monitor.controller;

import com.example.jvm_health_monitor.model.HealthMetrics;
import com.example.jvm_health_monitor.service.HealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    HealthService healthService = new HealthService();

    @GetMapping("/health")
    public HealthMetrics getHealth() {
        return healthService.collectMetrics();
    }

}
