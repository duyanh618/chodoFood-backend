package com.chodofood.controller;

import java.util.Map;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.*;

@ComponentScan(basePackages = "com.chodofood")
@RestController
@RequestMapping("/api")
public class TestController {
    
    @GetMapping("/ping")
    public String ping() {
        return "PONG - Server is alive!";
    }
    
    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "status", "UP",
            "timestamp", System.currentTimeMillis(),
            "service", "CHODOfood Backend"
        );
    }
}