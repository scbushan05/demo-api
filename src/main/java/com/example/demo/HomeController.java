package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1.0.0")
public class HomeController {

    @GetMapping
    public ResponseEntity<?> healthCheck() {
        return ResponseEntity.ok(
                Map.of("status", "UP", "version", "v1.0.0", "name", "Demo API")
        );
    }
}
