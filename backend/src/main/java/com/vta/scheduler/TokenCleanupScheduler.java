package com.vta.scheduler;

import com.vta.repository.PasswordResetTokenRepository;
import com.vta.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class TokenCleanupScheduler {

    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;

    @Scheduled(cron = "0 0 */6 * * ?") // Every 6 hours
    @Transactional
    public void cleanExpiredTokens() {
        long deletedRefreshTokens = refreshTokenRepository.deleteByExpiresAtBefore(LocalDateTime.now());
        long deletedResetTokens = passwordResetTokenRepository.deleteByExpiresAtBefore(LocalDateTime.now());
        if (deletedRefreshTokens > 0 || deletedResetTokens > 0) {
            log.info("Cleaned {} expired refresh tokens and {} expired reset tokens",
                deletedRefreshTokens, deletedResetTokens);
        }
    }
}
