package com.example.test.repository;

import com.example.test.entity.Hotel;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    @EntityGraph(attributePaths = {
            "photos", "policies",
            "checkin", "checkin.instructions",
            "rooms", "rooms.bedTypes", "rooms.roomAmenities", "rooms.photos", "rooms.views",
            "translations"
    })
    @Query("SELECT h FROM Hotel h WHERE h.hotelId = :hotelId")
    Optional<Hotel> findByHotelId(@Param("hotelId") Long hotelId);

}
