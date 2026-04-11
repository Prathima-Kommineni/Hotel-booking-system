package com.hotelbooking.controller;

import com.hotelbooking.dto.BookingRequest;
import com.hotelbooking.model.Booking;
import com.hotelbooking.model.User;
import com.hotelbooking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bookings")

public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<?> createBooking(@Valid @RequestPart("booking") BookingRequest request,
                                            @RequestPart(value = "idProof", required = false) MultipartFile idProof,
                                            @AuthenticationPrincipal User user) {
        try {
            String idProofUrl = null;
            if (idProof != null && !idProof.isEmpty()) {
                String uploadDir = "uploads/id-proofs";
                new File(uploadDir).mkdirs();
                String filename = System.currentTimeMillis() + "_" + idProof.getOriginalFilename();
                idProof.transferTo(new File(uploadDir + "/" + filename));
                idProofUrl = "/uploads/id-proofs/" + filename;
            }

            Booking booking = bookingService.createBooking(request, user, idProofUrl);
            return ResponseEntity.ok(toMap(booking));
        } catch (RuntimeException | IOException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/simple")
    public ResponseEntity<?> createBookingSimple(@Valid @RequestBody BookingRequest request,
                                                  @AuthenticationPrincipal User user) {
        try {
            Booking booking = bookingService.createBooking(request, user, null);
            return ResponseEntity.ok(toMap(booking));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/my")
    public ResponseEntity<?> getMyBookings(@AuthenticationPrincipal User user) {
        List<Booking> bookings = bookingService.getBookingsByUser(user.getId());
        return ResponseEntity.ok(bookings.stream().map(this::toMap).collect(Collectors.toList()));
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<?> getBookingsByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(bookingService.getBookingsByHotel(hotelId).stream()
                .map(this::toMap).collect(Collectors.toList()));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id,
                                            @AuthenticationPrincipal User user) {
        try {
            Booking booking = bookingService.cancelBooking(id, user);
            return ResponseEntity.ok(toMap(booking));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/calculate-price")
    public ResponseEntity<?> calculatePrice(@RequestParam Long roomCategoryId,
                                             @RequestParam String checkIn,
                                             @RequestParam String checkOut) {
        try {
            double price = bookingService.calculatePrice(roomCategoryId, checkIn, checkOut);
            return ResponseEntity.ok(Map.of("totalPrice", price));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    private Map<String, Object> toMap(Booking b) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", b.getId());
        map.put("hotelId", b.getHotel().getId());
        map.put("hotelName", b.getHotel().getName());
        map.put("roomCategoryId", b.getRoomCategory().getId());
        map.put("roomCategoryName", b.getRoomCategory().getName());
        map.put("guestName", b.getGuestName());
        map.put("email", b.getEmail());
        map.put("phone", b.getPhone());
        map.put("idProofUrl", b.getIdProofUrl());
        map.put("checkIn", b.getCheckIn().toString());
        map.put("checkOut", b.getCheckOut().toString());
        map.put("numPersons", b.getNumPersons());
        map.put("totalPrice", b.getTotalPrice());
        map.put("status", b.getStatus().name());
        map.put("createdAt", b.getCreatedAt() != null ? b.getCreatedAt().toString() : null);
        return map;
    }


    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
}
