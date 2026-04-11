package com.hotelbooking.controller;

import com.hotelbooking.dto.ReviewRequest;
import com.hotelbooking.model.Review;
import com.hotelbooking.model.User;
import com.hotelbooking.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reviews")

public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ResponseEntity<?> createReview(@Valid @RequestBody ReviewRequest request,
                                           @AuthenticationPrincipal User user) {
        try {
            Review review = reviewService.createReview(request, user);
            return ResponseEntity.ok(toMap(review));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<?> getReviewsByHotel(@PathVariable Long hotelId) {
        List<Review> reviews = reviewService.getReviewsByHotel(hotelId);
        return ResponseEntity.ok(reviews.stream().map(this::toMap).collect(Collectors.toList()));
    }

    private Map<String, Object> toMap(Review r) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", r.getId());
        map.put("rating", r.getRating());
        map.put("comment", r.getComment());
        map.put("userName", r.getUser().getName());
        map.put("hotelId", r.getHotel().getId());
        map.put("createdAt", r.getCreatedAt() != null ? r.getCreatedAt().toString() : null);
        return map;
    }


    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }
}
