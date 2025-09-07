package com.example.test.controller;

import com.example.test.dto.review.ReviewDto;
import com.example.test.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@Tag(name = "Reviews", description = "Cupid Reviews API")
public class ReviewController {

    private final ReviewService reviewService;

    @Operation(summary = "Sync reviews from Cupid API for a hotel")
    @PostMapping("/sync/{hotelId}")
    public ResponseEntity<Void> syncReviews(
            @Parameter(description = "Hotel ID", example = "1641879")
            @PathVariable Long hotelId,
            @RequestParam(defaultValue = "100") int reviewCount
    ) {
        reviewService.syncReviews(hotelId, reviewCount);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Get reviews for a hotel from DB")
    @GetMapping("/{hotelId}")
    public ResponseEntity<List<ReviewDto>> getReviews(
            @Parameter(description = "Hotel ID", example = "1641879")
            @PathVariable Long hotelId
    ) {
        List<ReviewDto> reviews = reviewService.getReviewsByHotel(hotelId);

        return ResponseEntity.ok(reviews);
    }
}
