package com.example.test.service.impl;

import com.example.test.client.CupidApiClient;
import com.example.test.dto.review.ReviewDto;
import com.example.test.entity.Hotel;
import com.example.test.entity.Review;
import com.example.test.mapper.ReviewMapper;
import com.example.test.repository.HotelRepository;
import com.example.test.repository.ReviewRepository;
import com.example.test.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final CupidApiClient cupidApiClient;
    private final ReviewRepository reviewRepository;
    private final ReviewMapper reviewMapper;
    private final HotelRepository hotelRepository;

    @Transactional
    @Override
    @CacheEvict(value = "reviews", key = "#hotelId")
    public void syncReviews(Long hotelId, int reviewCount) {
        Hotel hotel = hotelRepository.findByHotelId(hotelId)
                .orElseThrow(() -> new IllegalStateException("Hotel not found. Import it first."));

        List<ReviewDto> apiReviews = cupidApiClient.fetchHotelReviews(hotelId, reviewCount);

        Map<Long, Review> existingReviews = reviewRepository.findByHotel_HotelId(hotelId).stream()
                .collect(Collectors.toMap(Review::getReviewId, r -> r));

        List<Review> entities = apiReviews.stream()
                .map(dto -> {
                    Review review = existingReviews.getOrDefault(dto.getReviewId(), reviewMapper.toEntity(dto));
                    reviewMapper.updateFromDto(dto, review);
                    review.setHotel(hotel);
                    return review;
                })
                .collect(Collectors.toList());

        reviewRepository.saveAll(entities);
    }

    @Override
    @Cacheable(value = "reviews", key = "#hotelId")
    public List<ReviewDto> getReviewsByHotel(Long hotelId) {
        return reviewRepository.findByHotel_HotelId(hotelId)
                .stream()
                .map(reviewMapper::toDto)
                .collect(Collectors.toList());
    }
}