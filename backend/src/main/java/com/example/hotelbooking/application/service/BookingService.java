package com.example.hotelbooking.application.service;

import com.example.hotelbooking.application.dto.BookingDto;
import com.example.hotelbooking.application.dto.BookingRequest;
import com.example.hotelbooking.application.port.in.BookingUseCase;
import com.example.hotelbooking.application.port.out.BookingRepository;
import com.example.hotelbooking.application.port.out.RoomRepository;
import com.example.hotelbooking.domain.model.Booking;
import com.example.hotelbooking.domain.model.BookingStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService implements BookingUseCase {
    private final BookingRepository bookings;
    private final RoomRepository rooms;

    public BookingService(BookingRepository bookings, RoomRepository rooms) {
        this.bookings = bookings;
        this.rooms = rooms;
    }

    @Override
    @Transactional
    public BookingDto hold(BookingRequest req, String idempotencyKey, UUID userId) {
        var existing = bookings.findByIdempotencyKey(idempotencyKey);
        if (existing.isPresent())
            return toDto(existing.get());

        var room = rooms.findById(req.roomId())
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));
        if (room.getAvailableRooms() <= 0)
            throw new IllegalStateException("No rooms available");

        long nights = ChronoUnit.DAYS.between(req.checkIn(), req.checkOut());
        if (nights <= 0)
            throw new IllegalArgumentException("Check-out must be after check-in");

        var booking = new Booking();
        booking.setId(UUID.randomUUID());
        booking.setReference(randomRef());
        booking.setUserId(userId);
        booking.setRoomId(room.getId());
        booking.setGuestName(req.guestName());
        booking.setGuestEmail(req.guestEmail());
        booking.setCheckIn(req.checkIn());
        booking.setCheckOut(req.checkOut());
        booking.setNights((int) nights);
        booking.setTotalPrice(room.getPricePerNight().multiply(BigDecimal.valueOf(nights)));
        booking.setStatus(BookingStatus.HELD);
        booking.setIdempotencyKey(idempotencyKey);
        booking.setHoldExpiresAt(Instant.now().plus(15, ChronoUnit.MINUTES));
        booking.setCreatedAt(Instant.now());

        room.setAvailableRooms(room.getAvailableRooms() - 1);
        rooms.save(room);
        bookings.save(booking);
        return toDto(booking);
    }

    @Override
    @Transactional
    public BookingDto confirm(UUID id, UUID userId) {
        var b = bookings.findById(id).orElseThrow(() -> new IllegalArgumentException("Booking not found"));
        if (b.getStatus() == BookingStatus.CONFIRMED)
            return toDto(b);
        if (b.getStatus() != BookingStatus.HELD)
            throw new IllegalStateException("Cannot confirm — status " + b.getStatus());
        b.setStatus(BookingStatus.CONFIRMED);
        b.setConfirmedAt(Instant.now());
        b.setHoldExpiresAt(null);
        bookings.save(b);
        return toDto(b);
    }

    @Override
    @Transactional
    public boolean cancel(UUID id, UUID userId) {
        var b = bookings.findById(id).orElse(null);
        if (b == null)
            return false;
        if (userId != null && b.getUserId() != null && !b.getUserId().equals(userId))
            throw new SecurityException("Not your booking");
        if (b.getStatus() == BookingStatus.HELD || b.getStatus() == BookingStatus.CONFIRMED) {
            b.setStatus(BookingStatus.CANCELLED);
            var room = rooms.findById(b.getRoomId()).orElseThrow();
            room.setAvailableRooms(room.getAvailableRooms() + 1);
            rooms.save(room);
            bookings.save(b);
        }
        return true;
    }

    @Override
    public List<BookingDto> findByUser(UUID userId) {
        return bookings.findByUserId(userId).stream().map(this::toDto).toList();
    }

    @Override
    public BookingDto findByReference(String reference) {
        return bookings.findByReference(reference).map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));
    }

    private BookingDto toDto(Booking b) {
        var room = rooms.findById(b.getRoomId()).orElse(null);
        return new BookingDto(b.getId(), b.getReference(), b.getStatus().name(),
                room != null ? room.getHotelName() : "", room != null ? room.getCity() : "",
                room != null ? room.getRoomType() : "",
                b.getGuestName(), b.getGuestEmail(), b.getCheckIn(), b.getCheckOut(),
                b.getNights(), b.getTotalPrice(), b.getHoldExpiresAt(), b.getCreatedAt());
    }

    private String randomRef() {
        var chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        var sb = new StringBuilder();
        var rnd = new java.util.Random();
        for (int i = 0; i < 6; i++)
            sb.append(chars.charAt(rnd.nextInt(chars.length())));
        return sb.toString();
    }
}
