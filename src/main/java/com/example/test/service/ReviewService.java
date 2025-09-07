package com.example.test.service;

import com.example.test.dto.review.ReviewDto;

import java.util.List;

public interface ReviewService {
    void syncReviews(Long hotelId, int reviewCount);
    List<ReviewDto> getReviewsByHotel(Long hotelId);
}
