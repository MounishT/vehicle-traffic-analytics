package com.vta.repository;

import com.vta.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    long deleteByExpiresAtBefore(LocalDateTime now);

    long deleteByUserIdAndIsRevokedTrue(Long userId);

    long deleteByUserId(Long userId);
}
