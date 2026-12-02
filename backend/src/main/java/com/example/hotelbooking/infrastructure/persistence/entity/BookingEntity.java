package com.example.hotelbooking.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "bookings")
public class BookingEntity {
    @Id
    @Column(columnDefinition = "CHAR(36)")
    private UUID id;
    @Column(nullable = false, unique = true, length = 10)
    private String reference;
    @Column(name = "user_id", columnDefinition = "CHAR(36)")
    @JdbcTypeCode(SqlTypes.CHAR)
    private UUID userId;
    @Column(name = "room_id", nullable = false, columnDefinition = "CHAR(36)")
    @JdbcTypeCode(SqlTypes.CHAR)
    private UUID roomId;
    @Column(name = "guest_name", nullable = false, length = 100)
    private String guestName;
    @Column(name = "guest_email", nullable = false, length = 150)
    private String guestEmail;
    @Column(name = "check_in", nullable = false)
    private LocalDate checkIn;
    @Column(name = "check_out", nullable = false)
    private LocalDate checkOut;
    @Column(nullable = false)
    private int nights;
    @Column(name = "total_price", nullable = false)
    private BigDecimal totalPrice;
    @Column(nullable = false, length = 20)
    private String status;
    @Column(name = "idempotency_key", length = 100)
    private String idempotencyKey;
    @Column(name = "hold_expires_at")
    private Instant holdExpiresAt;
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
    @Column(name = "confirmed_at")
    private Instant confirmedAt;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String r) {
        this.reference = r;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID u) {
        this.userId = u;
    }

    public UUID getRoomId() {
        return roomId;
    }

    public void setRoomId(UUID r) {
        this.roomId = r;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String g) {
        this.guestName = g;
    }

    public String getGuestEmail() {
        return guestEmail;
    }

    public void setGuestEmail(String g) {
        this.guestEmail = g;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate c) {
        this.checkIn = c;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate c) {
        this.checkOut = c;
    }

    public int getNights() {
        return nights;
    }

    public void setNights(int n) {
        this.nights = n;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal t) {
        this.totalPrice = t;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String s) {
        this.status = s;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public void setIdempotencyKey(String i) {
        this.idempotencyKey = i;
    }

    public Instant getHoldExpiresAt() {
        return holdExpiresAt;
    }

    public void setHoldExpiresAt(Instant h) {
        this.holdExpiresAt = h;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant c) {
        this.createdAt = c;
    }

    public Instant getConfirmedAt() {
        return confirmedAt;
    }

    public void setConfirmedAt(Instant c) {
        this.confirmedAt = c;
    }
}
