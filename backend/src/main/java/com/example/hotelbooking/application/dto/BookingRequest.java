package com.example.hotelbooking.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record BookingRequest(@NotNull UUID roomId, @NotBlank String guestName,
                             @NotBlank @Email String guestEmail,
                             @NotNull LocalDate checkIn, @NotNull LocalDate checkOut) {}
