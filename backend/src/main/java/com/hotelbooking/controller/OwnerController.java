package com.hotelbooking.controller;

import com.hotelbooking.model.Hotel;
import com.hotelbooking.model.User;
import com.hotelbooking.service.BookingService;
import com.hotelbooking.service.HotelService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/owner")

public class OwnerController {

    private final HotelService hotelService;
    private final BookingService bookingService;

    @GetMapping("/hotels")
    @PreAuthorize("hasAnyRole('OWNER','ADMIN')")
    public ResponseEntity<?> getMyHotels(@AuthenticationPrincipal User user) {
        List<Hotel> hotels = hotelService.getHotelsByOwner(user.getId());
        return ResponseEntity.ok(hotels.stream().map(h -> {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", h.getId());
            map.put("name", h.getName());
            map.put("location", h.getLocation());
            map.put("rating", h.getRating());
            map.put("imageUrl", h.getImageUrl());
            return map;
        }).collect(Collectors.toList()));
    }

    @GetMapping("/bookings/{hotelId}")
    @PreAuthorize("hasAnyRole('OWNER','ADMIN')")
    public ResponseEntity<?> getHotelBookings(@PathVariable Long hotelId) {
        return ResponseEntity.ok(bookingService.getBookingsByHotel(hotelId).stream().map(b -> {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", b.getId());
            map.put("guestName", b.getGuestName());
            map.put("roomCategory", b.getRoomCategory().getName());
            map.put("checkIn", b.getCheckIn().toString());
            map.put("checkOut", b.getCheckOut().toString());
            map.put("numPersons", b.getNumPersons());
            map.put("totalPrice", b.getTotalPrice());
            map.put("status", b.getStatus().name());
            return map;
        }).collect(Collectors.toList()));
    }


    public OwnerController(HotelService hotelService, BookingService bookingService) {
        this.hotelService = hotelService;
        this.bookingService = bookingService;
    }
}
