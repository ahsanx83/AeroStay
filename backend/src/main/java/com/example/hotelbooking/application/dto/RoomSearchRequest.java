package com.example.hotelbooking.application.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record RoomSearchRequest(@NotBlank String city, LocalDate checkIn, LocalDate checkOut, @Min(1) int guests) {}
