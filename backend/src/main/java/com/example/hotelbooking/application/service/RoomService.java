package com.example.hotelbooking.application.service;

import com.example.hotelbooking.application.dto.RoomDto;
import com.example.hotelbooking.application.dto.RoomSearchRequest;
import com.example.hotelbooking.application.port.in.RoomUseCase;
import com.example.hotelbooking.application.port.out.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RoomService implements RoomUseCase {
    private final RoomRepository rooms;
    public RoomService(RoomRepository rooms) { this.rooms = rooms; }

    @Override
    public List<RoomDto> search(RoomSearchRequest req) {
        return rooms.searchByCity(req.city(), req.guests()).stream()
                .map(r -> new RoomDto(r.getId(), r.getHotelName(), r.getCity(),
                        r.getRoomType(), r.getPricePerNight(), r.getAvailableRooms()))
                .toList();
    }

    @Override
    public List<String> listCities() {
        return rooms.findAllCities();
    }

    @Override
    public RoomDto getById(UUID id) {
        var r = rooms.findById(id).orElseThrow(() -> new IllegalArgumentException("Room not found"));
        return new RoomDto(r.getId(), r.getHotelName(), r.getCity(),
                r.getRoomType(), r.getPricePerNight(), r.getAvailableRooms());
    }
}
