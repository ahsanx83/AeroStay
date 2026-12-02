package com.example.hotelbooking.infrastructure.persistence;

import com.example.hotelbooking.application.port.out.RoomRepository;
import com.example.hotelbooking.domain.model.Room;
import com.example.hotelbooking.infrastructure.persistence.entity.RoomEntity;
import com.example.hotelbooking.infrastructure.persistence.repository.JpaRoomRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class RoomRepositoryAdapter implements RoomRepository {
    private final JpaRoomRepository jpa;

    public RoomRepositoryAdapter(JpaRoomRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Room> searchByCity(String city, int guests) {
        return jpa.search(city, guests).stream().map(this::toDomain).toList();
    }

    @Override
    public List<String> findAllCities() {
        return jpa.findDistinctCities();
    }

    @Override
    public Optional<Room> findById(UUID id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public Room save(Room room) {
        var e = jpa.findById(room.getId()).orElseGet(RoomEntity::new);
        e.setId(room.getId());
        e.setHotelName(room.getHotelName());
        e.setCity(room.getCity());
        e.setRoomType(room.getRoomType());
        e.setPricePerNight(room.getPricePerNight());
        e.setTotalRooms(room.getTotalRooms());
        e.setAvailableRooms(room.getAvailableRooms());
        var saved = jpa.save(e);
        return toDomain(saved);
    }

    private Room toDomain(RoomEntity e) {
        return new Room(e.getId(), e.getHotelName(), e.getCity(), e.getRoomType(),
                e.getPricePerNight(), e.getTotalRooms(), e.getAvailableRooms(), e.getVersion());
    }
}
