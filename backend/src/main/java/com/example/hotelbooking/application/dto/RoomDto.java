package com.example.hotelbooking.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record RoomDto(UUID id, String hotelName, String city, String roomType,
                      BigDecimal pricePerNight, int availableRooms) {}
