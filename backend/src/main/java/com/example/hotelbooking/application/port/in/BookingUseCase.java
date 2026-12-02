package com.example.hotelbooking.application.port.in;

import com.example.hotelbooking.application.dto.BookingDto;
import com.example.hotelbooking.application.dto.BookingRequest;
import java.util.List;
import java.util.UUID;

public interface BookingUseCase {
    BookingDto hold(BookingRequest req, String idempotencyKey, UUID userId);
    BookingDto confirm(UUID id, UUID userId);
    boolean cancel(UUID id, UUID userId);
    List<BookingDto> findByUser(UUID userId);
    BookingDto findByReference(String reference);
}
