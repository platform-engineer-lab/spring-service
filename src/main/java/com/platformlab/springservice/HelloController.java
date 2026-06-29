package com.platformlab.springservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HelloController {

    private final String version = System.getenv().getOrDefault("APP_VERSION", "dev");

    @GetMapping("/")
    public Map<String, String> hello() {
        return Map.of("service", "spring-service", "version", version);
    }

    @GetMapping("/healthz")
    public Map<String, String> healthz() {
        return Map.of("status", "ok");
    }
}
