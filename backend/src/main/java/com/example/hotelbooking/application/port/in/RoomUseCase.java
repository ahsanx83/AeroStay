package com.example.hotelbooking.application.port.in;

import com.example.hotelbooking.application.dto.RoomDto;
import com.example.hotelbooking.application.dto.RoomSearchRequest;
import java.util.List;
import java.util.UUID;

public interface RoomUseCase {
    List<RoomDto> search(RoomSearchRequest req);
    RoomDto getById(UUID id);
    List<String> listCities();
}
