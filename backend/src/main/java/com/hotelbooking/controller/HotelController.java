package com.hotelbooking.controller;

import com.hotelbooking.dto.HotelRequest;
import com.hotelbooking.model.Hotel;
import com.hotelbooking.model.User;
import com.hotelbooking.service.HotelService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hotels")

public class HotelController {

    private final HotelService hotelService;

    @GetMapping
    public ResponseEntity<?> getAllHotels(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Double minRating,
            @RequestParam(required = false) Integer persons,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String acType) {

        List<Hotel> hotels;
        if (location != null || minPrice != null || maxPrice != null ||
            minRating != null || persons != null || category != null || acType != null) {
            hotels = hotelService.searchHotels(location, minPrice, maxPrice, minRating, persons, category, acType);
        } else {
            hotels = hotelService.getAllHotels();
        }

        List<Map<String, Object>> response = hotels.stream().map(this::toMap).collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getHotel(@PathVariable Long id) {
        try {
            Hotel hotel = hotelService.getHotelById(id);
            Map<String, Object> response = toDetailMap(hotel);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/locations")
    public ResponseEntity<?> getLocations() {
        return ResponseEntity.ok(hotelService.getAllLocations());
    }

    @PostMapping
    public ResponseEntity<?> createHotel(@Valid @RequestBody HotelRequest request,
                                          @AuthenticationPrincipal User user) {
        try {
            Hotel hotel = hotelService.createHotel(request, user);
            return ResponseEntity.ok(toMap(hotel));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateHotel(@PathVariable Long id,
                                          @Valid @RequestBody HotelRequest request,
                                          @AuthenticationPrincipal User user) {
        try {
            Hotel hotel = hotelService.updateHotel(id, request, user);
            return ResponseEntity.ok(toMap(hotel));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteHotel(@PathVariable Long id,
                                          @AuthenticationPrincipal User user) {
        try {
            hotelService.deleteHotel(id, user);
            return ResponseEntity.ok(Map.of("message", "Hotel deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    private Map<String, Object> toMap(Hotel h) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", h.getId());
        map.put("name", h.getName());
        map.put("location", h.getLocation());
        map.put("description", h.getDescription());
        map.put("rating", h.getRating());
        map.put("imageUrl", h.getImageUrl());
        map.put("ownerId", h.getOwner() != null ? h.getOwner().getId() : null);
        return map;
    }

    private Map<String, Object> toDetailMap(Hotel h) {
        Map<String, Object> map = toMap(h);

        if (h.getRoomCategories() != null) {
            map.put("roomCategories", h.getRoomCategories().stream().map(r -> {
                Map<String, Object> rm = new LinkedHashMap<>();
                rm.put("id", r.getId());
                rm.put("name", r.getName());
                rm.put("acType", r.getAcType().name());
                rm.put("pricePerNight", r.getPricePerNight());
                rm.put("maxPersons", r.getMaxPersons());
                rm.put("totalRooms", r.getTotalRooms());
                rm.put("availableRooms", r.getAvailableRooms());
                rm.put("images", r.getImages());
                rm.put("description", r.getDescription());
                return rm;
            }).collect(Collectors.toList()));
        }

        if (h.getAmenities() != null) {
            map.put("amenities", h.getAmenities().stream().map(a -> {
                Map<String, Object> am = new LinkedHashMap<>();
                am.put("id", a.getId());
                am.put("name", a.getName());
                am.put("icon", a.getIcon());
                return am;
            }).collect(Collectors.toList()));
        }

        if (h.getReviews() != null) {
            map.put("reviews", h.getReviews().stream().map(rv -> {
                Map<String, Object> rvm = new LinkedHashMap<>();
                rvm.put("id", rv.getId());
                rvm.put("rating", rv.getRating());
                rvm.put("comment", rv.getComment());
                rvm.put("userName", rv.getUser().getName());
                rvm.put("createdAt", rv.getCreatedAt() != null ? rv.getCreatedAt().toString() : null);
                return rvm;
            }).collect(Collectors.toList()));
        }

        return map;
    }


    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }
}
