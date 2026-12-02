package com.example.hotelbooking.application.port.out;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository {
    void save(UUID userId, String token, Instant expiresAt);
    Optional<UUID> findValidUserId(String token);
    void revoke(String token);
}
