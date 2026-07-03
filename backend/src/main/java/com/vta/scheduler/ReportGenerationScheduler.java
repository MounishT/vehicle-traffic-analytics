package com.vta.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ReportGenerationScheduler {

    @Scheduled(cron = "0 0 1 * * ?") // Daily at 1 AM
    public void generateDailyReports() {
        log.info("Generating daily reports...");
    }

    @Scheduled(cron = "0 0 2 * * MON") // Weekly on Monday at 2 AM
    public void generateWeeklyReports() {
        log.info("Generating weekly reports...");
    }

    @Scheduled(cron = "0 0 3 1 * ?") // Monthly on 1st at 3 AM
    public void generateMonthlyReports() {
        log.info("Generating monthly reports...");
    }
}
