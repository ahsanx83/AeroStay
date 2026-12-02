package com.example.hotelbooking.application.port.out;

import com.example.hotelbooking.domain.model.Room;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RoomRepository {
    List<Room> searchByCity(String city, int guests);
    Optional<Room> findById(UUID id);
    Room save(Room room);
    List<String>findAllCities();
}
