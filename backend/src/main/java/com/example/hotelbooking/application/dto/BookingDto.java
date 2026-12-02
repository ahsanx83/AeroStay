package com.example.hotelbooking.application.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record BookingDto(UUID id, String reference, String status, String hotelName,
                         String city, String roomType, String guestName, String guestEmail,
                         LocalDate checkIn, LocalDate checkOut, int nights,
                         BigDecimal totalPrice, Instant holdExpiresAt, Instant createdAt) {}
