package com.example.hotelbooking.api.controller;

import com.example.hotelbooking.application.dto.BookingDto;
import com.example.hotelbooking.application.dto.BookingRequest;
import com.example.hotelbooking.application.port.in.BookingUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingUseCase bookings;

    public BookingController(BookingUseCase bookings) {
        this.bookings = bookings;
    }

    @PostMapping("/hold")
    public ResponseEntity<BookingDto> hold(
            @Valid @RequestBody BookingRequest req,
            @RequestHeader(value = "Idempotency-Key", required = false) String idemKey,
            @AuthenticationPrincipal String uid) {
        var key = (idemKey == null || idemKey.isBlank()) ? UUID.randomUUID().toString() : idemKey;
        UUID userId = uid != null ? UUID.fromString(uid) : null;
        return ResponseEntity.ok(bookings.hold(req, key, userId));
    }

    @PostMapping("/{id}/confirm")
    public ResponseEntity<BookingDto> confirm(@PathVariable UUID id, @AuthenticationPrincipal String uid) {
        UUID userId = uid != null ? UUID.fromString(uid) : null;
        return ResponseEntity.ok(bookings.confirm(id, userId));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancel(@PathVariable UUID id, @AuthenticationPrincipal String uid) {
        UUID userId = uid != null ? UUID.fromString(uid) : null;
        return bookings.cancel(id, userId) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/my")
    public List<BookingDto> my(@AuthenticationPrincipal String uid) {
        return bookings.findByUser(UUID.fromString(uid));
    }

    @GetMapping("/reference/{reference}")
    public BookingDto byReference(@PathVariable String reference) {
        return bookings.findByReference(reference.toUpperCase());
    }
}
