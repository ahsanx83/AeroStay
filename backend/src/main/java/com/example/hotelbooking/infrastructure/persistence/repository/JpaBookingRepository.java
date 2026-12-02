package com.example.hotelbooking.infrastructure.persistence.repository;

import com.example.hotelbooking.infrastructure.persistence.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JpaBookingRepository extends JpaRepository<BookingEntity, UUID> {
    Optional<BookingEntity> findByIdempotencyKey(String key);
    Optional<BookingEntity> findByReference(String reference);
    List<BookingEntity> findByUserIdOrderByCreatedAtDesc(UUID userId);
    List<BookingEntity> findByStatusAndHoldExpiresAtBefore(String status, java.time.Instant cutoff);
}
