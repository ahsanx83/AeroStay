package com.example.hotelbooking.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "rooms")
public class RoomEntity {
    @Id
    @Column(columnDefinition = "CHAR(36)")
    private UUID id;
    @Column(name = "hotel_name", nullable = false, length = 150)
    private String hotelName;
    @Column(nullable = false, length = 100)
    private String city;
    @Column(name = "room_type", nullable = false, length = 50)
    private String roomType;
    @Column(name = "price_per_night", nullable = false)
    private BigDecimal pricePerNight;
    @Column(name = "total_rooms", nullable = false)
    private int totalRooms;
    @Column(name = "available_rooms", nullable = false)
    private int availableRooms;
    @Version
    @Column(nullable = false)
    private long version;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String h) {
        this.hotelName = h;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String c) {
        this.city = c;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String r) {
        this.roomType = r;
    }

    public BigDecimal getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(BigDecimal p) {
        this.pricePerNight = p;
    }

    public int getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(int t) {
        this.totalRooms = t;
    }

    public int getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(int a) {
        this.availableRooms = a;
    }

    public long getVersion() {
        return version;
    }

    public void setVersion(long v) {
        this.version = v;
    }
}
