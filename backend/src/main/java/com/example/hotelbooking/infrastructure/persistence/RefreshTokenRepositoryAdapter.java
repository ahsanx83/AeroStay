package com.example.hotelbooking.infrastructure.persistence;

import com.example.hotelbooking.application.port.out.RefreshTokenRepository;
import com.example.hotelbooking.infrastructure.persistence.entity.RefreshTokenEntity;
import com.example.hotelbooking.infrastructure.persistence.repository.JpaRefreshTokenRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Component
public class RefreshTokenRepositoryAdapter implements RefreshTokenRepository {
    private final JpaRefreshTokenRepository jpa;

    public RefreshTokenRepositoryAdapter(JpaRefreshTokenRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void save(UUID userId, String token, Instant expiresAt) {
        var e = new RefreshTokenEntity();
        e.setId(UUID.randomUUID());
        e.setUserId(userId);
        e.setToken(token);
        e.setExpiresAt(expiresAt);
        e.setRevoked(false);
        jpa.save(e);
    }

    @Override
    public Optional<UUID> findValidUserId(String token) {
        return jpa.findByTokenAndRevokedFalse(token)
                .filter(e -> e.getExpiresAt().isAfter(Instant.now()))
                .map(RefreshTokenEntity::getUserId);
    }

    @Override
    public void revoke(String token) {
        jpa.findByTokenAndRevokedFalse(token).ifPresent(e -> {
            e.setRevoked(true);
            jpa.save(e);
        });
    }
}
