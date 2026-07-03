package com.vta.scheduler;

import com.vta.repository.AlertRepository;
import com.vta.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class AlertCleanupScheduler {

    private final AlertRepository alertRepository;
    private final AuditLogRepository auditLogRepository;

    @Scheduled(cron = "0 0 2 * * ?") // Every day at 2 AM
    @Transactional
    public void cleanOldAlerts() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(90);
        log.info("Cleaning alerts older than {}", cutoff);
    }

    @Scheduled(cron = "0 0 3 * * ?") // Every day at 3 AM
    @Transactional
    public void cleanOldAuditLogs() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(365);
        long deleted = auditLogRepository.deleteByOccurredAtBefore(cutoff);
        log.info("Deleted {} audit logs older than {}", deleted, cutoff);
    }
}
