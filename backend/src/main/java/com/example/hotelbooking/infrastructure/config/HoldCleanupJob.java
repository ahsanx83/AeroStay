package com.example.hotelbooking.infrastructure.config;

import com.example.hotelbooking.application.port.out.BookingRepository;
import com.example.hotelbooking.application.port.out.RoomRepository;
import com.example.hotelbooking.domain.model.BookingStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class HoldCleanupJob {
    private static final Logger log = LoggerFactory.getLogger(HoldCleanupJob.class);
    private final BookingRepository bookings;
    private final RoomRepository rooms;
    public HoldCleanupJob(BookingRepository bookings, RoomRepository rooms) { this.bookings = bookings; this.rooms = rooms; }

    @Scheduled(fixedDelay = 60_000)
    @Transactional
    public void expireHolds() {
        var expired = bookings.findExpiredHolds();
        for (var b : expired) {
            b.setStatus(BookingStatus.EXPIRED);
            bookings.save(b);
            rooms.findById(b.getRoomId()).ifPresent(room -> {
                room.setAvailableRooms(room.getAvailableRooms() + 1);
                rooms.save(room);
            });
        }
        if (!expired.isEmpty()) log.info("Expired {} stale holds", expired.size());
    }
}
