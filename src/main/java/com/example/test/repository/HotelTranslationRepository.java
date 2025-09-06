package com.example.test.repository;

import com.example.test.entity.HotelTranslation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HotelTranslationRepository extends JpaRepository<HotelTranslation, Long> {
    Optional<HotelTranslation> findByHotel_HotelIdAndLanguage(Long hotelId, String language);
}
