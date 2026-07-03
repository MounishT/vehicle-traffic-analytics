package com.vta.scheduler;

import com.vta.service.interfaces.AiServiceClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AiHealthCheckScheduler {

    private final AiServiceClient aiServiceClient;

    @Scheduled(fixedRate = 30000) // Every 30 seconds
    public void checkAiServiceHealth() {
        boolean healthy = aiServiceClient.isHealthy();
        if (!healthy) {
            log.warn("AI Service health check failed");
        }
    }
}
