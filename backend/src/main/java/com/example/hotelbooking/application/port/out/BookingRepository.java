package com.example.hotelbooking.application.port.out;

import com.example.hotelbooking.domain.model.Booking;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookingRepository {
    Optional<Booking> findByIdempotencyKey(String key);
    Optional<Booking> findById(UUID id);
    Optional<Booking> findByReference(String reference);
    List<Booking> findByUserId(UUID userId);
    Booking save(Booking booking);
    List<Booking> findExpiredHolds();
}
