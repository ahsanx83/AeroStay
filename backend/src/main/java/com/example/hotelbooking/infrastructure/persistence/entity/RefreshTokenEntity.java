package com.example.hotelbooking.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "refresh_tokens")
public class RefreshTokenEntity {
    @Id
    @Column(columnDefinition = "CHAR(36)")
    private UUID id;
    @Column(name = "user_id", nullable = false, columnDefinition = "CHAR(36)")
    private UUID userId;
    @Column(nullable = false, unique = true, length = 200)
    private String token;
    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;
    @Column(nullable = false)
    private boolean revoked;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID u) {
        this.userId = u;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String t) {
        this.token = t;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant e) {
        this.expiresAt = e;
    }

    public boolean isRevoked() {
        return revoked;
    }

    public void setRevoked(boolean r) {
        this.revoked = r;
    }
}
