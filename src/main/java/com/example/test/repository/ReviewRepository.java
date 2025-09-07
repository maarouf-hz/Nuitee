package com.example.test.repository;

import com.example.test.entity.Hotel;
import com.example.test.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByHotel(Hotel hotel);

    // or directly by nested property
    List<Review> findByHotel_HotelId(Long hotelId);
    Optional<Review> findByHotelAndReviewId(Hotel hotel, Long reviewId);
}
