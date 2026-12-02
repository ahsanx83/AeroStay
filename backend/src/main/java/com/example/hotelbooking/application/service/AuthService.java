package com.example.hotelbooking.application.service;

import com.example.hotelbooking.application.dto.*;
import com.example.hotelbooking.application.port.in.AuthUseCase;
import com.example.hotelbooking.application.port.out.*;
import com.example.hotelbooking.domain.model.Role;
import com.example.hotelbooking.domain.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class AuthService implements AuthUseCase {
    private final UserRepository users;
    private final RefreshTokenRepository refreshTokens;
    private final PasswordHasher hasher;
    private final TokenGenerator tokens;

    public AuthService(UserRepository users, RefreshTokenRepository refreshTokens,
            PasswordHasher hasher, TokenGenerator tokens) {
        this.users = users;
        this.refreshTokens = refreshTokens;
        this.hasher = hasher;
        this.tokens = tokens;
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest req) {
        if (users.existsByEmail(req.email().toLowerCase()))
            throw new IllegalStateException("Email already registered");
        var user = new User(UUID.randomUUID(), req.fullName(), req.email().toLowerCase(),
                hasher.hash(req.password()), Role.CUSTOMER, Instant.now());
        users.save(user);
        return issueTokens(user);
    }

    @Override
    public AuthResponse login(LoginRequest req, String requiredRole) {
        var user = users.findByEmail(req.email().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!hasher.matches(req.password(), user.getPasswordHash()))
            throw new IllegalArgumentException("Invalid credentials");
        if (requiredRole != null && !user.getRole().name().equals(requiredRole))
            throw new IllegalArgumentException("Access denied — requires role " + requiredRole);
        return issueTokens(user);
    }

    @Override
    @Transactional
    public AuthResponse refresh(String refreshToken) {
        var userId = refreshTokens.findValidUserId(refreshToken)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));
        refreshTokens.revoke(refreshToken);
        var user = users.findById(userId).orElseThrow();
        return issueTokens(user);
    }

    @Override
    @Transactional
    public void logout(String refreshToken) {
        refreshTokens.revoke(refreshToken);
    }

    private AuthResponse issueTokens(User user) {
        var access = tokens.generateAccessToken(user);
        var refresh = tokens.generateRefreshToken();
        refreshTokens.save(user.getId(), refresh, Instant.now().plusSeconds(604800));
        return new AuthResponse(access.token(), refresh, access.expiresAt(),
                new AuthResponse.UserDto(user.getId(), user.getFullName(), user.getEmail(), user.getRole().name()));
    }
}
