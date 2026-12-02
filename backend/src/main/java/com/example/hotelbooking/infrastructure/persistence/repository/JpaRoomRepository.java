package com.example.hotelbooking.infrastructure.persistence.repository;

import com.example.hotelbooking.infrastructure.persistence.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.UUID;

public interface JpaRoomRepository extends JpaRepository<RoomEntity, UUID> {
    @Query("select r from RoomEntity r where lower(r.city) = lower(:city) and r.availableRooms >= :guests")
    List<RoomEntity> search(@Param("city") String city, @Param("guests") int guests);

    @Query("select distinct r.city from RoomEntity r order by r.city asc")
    List<String> findDistinctCities();
}
