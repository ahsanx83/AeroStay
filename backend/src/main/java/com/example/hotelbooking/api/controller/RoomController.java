package com.example.hotelbooking.api.controller;

import com.example.hotelbooking.application.dto.RoomDto;
import com.example.hotelbooking.application.dto.RoomSearchRequest;
import com.example.hotelbooking.application.port.in.RoomUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomUseCase rooms;

    public RoomController(RoomUseCase rooms) {
        this.rooms = rooms;
    }

    @PostMapping("/search")
    public List<RoomDto> search(@Valid @RequestBody RoomSearchRequest req) {
        return rooms.search(req);
    }

    @GetMapping("/cities")
    public List<String> cities() {
        return rooms.listCities();
    }

    @GetMapping("/{id}")
    public RoomDto get(@PathVariable UUID id) {
        return rooms.getById(id);
    }
}
