package com.example.hotelbooking.application.port.out;

import com.example.hotelbooking.domain.model.User;
import java.time.Instant;

public interface TokenGenerator {
    GeneratedToken generateAccessToken(User user);
    String generateRefreshToken();
    record GeneratedToken(String token, Instant expiresAt) {}
}
