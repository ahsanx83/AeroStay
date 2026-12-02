package com.example.hotelbooking.application.dto;

import java.time.Instant;
import java.util.UUID;

public record AuthResponse(String accessToken, String refreshToken, Instant expiresAt, UserDto user) {
    public record UserDto(UUID id, String fullName, String email, String role) {}
}
