package com.example.hotelbooking.infrastructure.persistence;

import com.example.hotelbooking.application.port.out.BookingRepository;
import com.example.hotelbooking.domain.model.Booking;
import com.example.hotelbooking.domain.model.BookingStatus;
import com.example.hotelbooking.infrastructure.persistence.entity.BookingEntity;
import com.example.hotelbooking.infrastructure.persistence.repository.JpaBookingRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class BookingRepositoryAdapter implements BookingRepository {
    private final JpaBookingRepository jpa;
    public BookingRepositoryAdapter(JpaBookingRepository jpa) { this.jpa = jpa; }

    @Override public Optional<Booking> findByIdempotencyKey(String key) { return jpa.findByIdempotencyKey(key).map(this::toDomain); }
    @Override public Optional<Booking> findById(UUID id) { return jpa.findById(id).map(this::toDomain); }
    @Override public Optional<Booking> findByReference(String reference) { return jpa.findByReference(reference).map(this::toDomain); }
    @Override public List<Booking> findByUserId(UUID userId) { return jpa.findByUserIdOrderByCreatedAtDesc(userId).stream().map(this::toDomain).toList(); }

    @Override
    public Booking save(Booking b) {
        var e = jpa.findById(b.getId()).orElseGet(BookingEntity::new);
        e.setId(b.getId()); e.setReference(b.getReference()); e.setUserId(b.getUserId());
        e.setRoomId(b.getRoomId()); e.setGuestName(b.getGuestName()); e.setGuestEmail(b.getGuestEmail());
        e.setCheckIn(b.getCheckIn()); e.setCheckOut(b.getCheckOut()); e.setNights(b.getNights());
        e.setTotalPrice(b.getTotalPrice()); e.setStatus(b.getStatus().name());
        e.setIdempotencyKey(b.getIdempotencyKey()); e.setHoldExpiresAt(b.getHoldExpiresAt());
        e.setCreatedAt(b.getCreatedAt()); e.setConfirmedAt(b.getConfirmedAt());
        var saved = jpa.save(e);
        return toDomain(saved);
    }

    @Override
    public List<Booking> findExpiredHolds() {
        return jpa.findByStatusAndHoldExpiresAtBefore("HELD", Instant.now())
                .stream().map(this::toDomain).toList();
    }

    private Booking toDomain(BookingEntity e) {
        var b = new Booking();
        b.setId(e.getId()); b.setReference(e.getReference()); b.setUserId(e.getUserId());
        b.setRoomId(e.getRoomId()); b.setGuestName(e.getGuestName()); b.setGuestEmail(e.getGuestEmail());
        b.setCheckIn(e.getCheckIn()); b.setCheckOut(e.getCheckOut()); b.setNights(e.getNights());
        b.setTotalPrice(e.getTotalPrice()); b.setStatus(BookingStatus.valueOf(e.getStatus()));
        b.setIdempotencyKey(e.getIdempotencyKey()); b.setHoldExpiresAt(e.getHoldExpiresAt());
        b.setCreatedAt(e.getCreatedAt()); b.setConfirmedAt(e.getConfirmedAt());
        return b;
    }
}
