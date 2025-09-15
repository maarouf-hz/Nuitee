package com.example.test.repository;

import com.example.test.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    @Query("""
    SELECT DISTINCT h FROM Hotel h
    LEFT JOIN FETCH h.photos
    LEFT JOIN FETCH h.policies
    LEFT JOIN FETCH h.facilities
    LEFT JOIN FETCH h.translations t
    LEFT JOIN FETCH h.checkin c
    LEFT JOIN FETCH c.instructions
    LEFT JOIN FETCH h.rooms r
    LEFT JOIN FETCH r.bedTypes
    LEFT JOIN FETCH r.roomAmenities
    LEFT JOIN FETCH r.photos
    LEFT JOIN FETCH r.views
    WHERE h.hotelId = :hotelId
""")
    Optional<Hotel> findByHotelId(@Param("hotelId") Long hotelId);

    @Query("""
    SELECT DISTINCT h FROM Hotel h
    LEFT JOIN FETCH h.photos
    LEFT JOIN FETCH h.policies
    LEFT JOIN FETCH h.facilities
    LEFT JOIN FETCH h.translations t
    LEFT JOIN FETCH h.checkin c
    LEFT JOIN FETCH c.instructions
    LEFT JOIN FETCH h.rooms r
    LEFT JOIN FETCH r.bedTypes
    LEFT JOIN FETCH r.roomAmenities
    LEFT JOIN FETCH r.photos
    LEFT JOIN FETCH r.views
    WHERE h.hotelId = :hotelId AND h.cupidId = :cupidId
""")
    Optional<Hotel> findByHotelIdAndCupidId(@Param("hotelId") Long hotelId, @Param("cupidId") Long cupidId);

    @Query("""
    SELECT DISTINCT h FROM Hotel h
    LEFT JOIN FETCH h.photos
    LEFT JOIN FETCH h.policies
    LEFT JOIN FETCH h.facilities
    LEFT JOIN FETCH h.translations t
    LEFT JOIN FETCH h.checkin c
    LEFT JOIN FETCH c.instructions
    LEFT JOIN FETCH h.rooms r
    LEFT JOIN FETCH r.bedTypes
    LEFT JOIN FETCH r.roomAmenities
    LEFT JOIN FETCH r.photos
    LEFT JOIN FETCH r.views
    WHERE h.hotelId = :hotelId
""")
    Optional<Hotel> findHotelWithAllData(@Param("hotelId") Long hotelId);

}
