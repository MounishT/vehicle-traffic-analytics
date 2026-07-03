package com.vta.controller;

import com.vta.service.interfaces.AiServiceClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
@Tag(name = "AI Service Health", description = "AI Service health check APIs")
public class AiServiceHealthController {

    private final AiServiceClient aiServiceClient;

    @GetMapping("/health")
    @Operation(summary = "Check AI service health status")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Map<String, Object>> checkHealth() {
        boolean healthy = aiServiceClient.isHealthy();

        Map<String, Object> status = new LinkedHashMap<>();
        status.put("service", "AI Detection Service");
        status.put("status", healthy ? "HEALTHY" : "DEGRADED");
        status.put("timestamp", java.time.LocalDateTime.now().toString());

        return healthy ? ResponseEntity.ok(status)
                      : ResponseEntity.status(503).body(status);
    }
}
