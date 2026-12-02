package com.example.hotelbooking.infrastructure.security;

import com.example.hotelbooking.application.port.out.TokenGenerator;
import com.example.hotelbooking.domain.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.Map;

@Component
public class JwtTokenGenerator implements TokenGenerator {
    private final SecretKey key;
    private final long expirationMs;
    private final SecureRandom random = new SecureRandom();

    public JwtTokenGenerator(@Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration-ms}") long expirationMs) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    @Override
    public GeneratedToken generateAccessToken(User user) {
        var now = Instant.now();
        var exp = now.plusMillis(expirationMs);
        var token = Jwts.builder()
                .subject(user.getId().toString())
                .claims(Map.of(
                        "email", user.getEmail(),
                        "role", user.getRole().name(),
                        "uid", user.getId().toString()))
                .issuedAt(Date.from(now))
                .expiration(Date.from(exp))
                .signWith(key)
                .compact();
        return new GeneratedToken(token, exp);
    }

    @Override
    public String generateRefreshToken() {
        var bytes = new byte[64];
        random.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
