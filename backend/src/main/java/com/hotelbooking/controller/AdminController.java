package com.hotelbooking.controller;

import com.hotelbooking.model.*;
import com.hotelbooking.repository.*;
import com.hotelbooking.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")

public class AdminController {

    private final UserRepository userRepository;
    private final HotelRepository hotelRepository;
    private final BookingRepository bookingRepository;

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllUsers() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users.stream().map(u -> {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", u.getId());
            map.put("name", u.getName());
            map.put("email", u.getEmail());
            map.put("mobile", u.getMobile());
            map.put("userId", u.getUserId());
            map.put("role", u.getRole().name());
            map.put("createdAt", u.getCreatedAt() != null ? u.getCreatedAt().toString() : null);
            return map;
        }).collect(Collectors.toList()));
    }

    @GetMapping("/bookings")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllBookings() {
        List<Booking> bookings = bookingRepository.findAll();
        return ResponseEntity.ok(bookings.stream().map(b -> {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", b.getId());
            map.put("guestName", b.getGuestName());
            map.put("hotelName", b.getHotel().getName());
            map.put("roomCategory", b.getRoomCategory().getName());
            map.put("checkIn", b.getCheckIn().toString());
            map.put("checkOut", b.getCheckOut().toString());
            map.put("totalPrice", b.getTotalPrice());
            map.put("status", b.getStatus().name());
            map.put("createdAt", b.getCreatedAt() != null ? b.getCreatedAt().toString() : null);
            return map;
        }).collect(Collectors.toList()));
    }

    @GetMapping("/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getStats() {
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("totalUsers", userRepository.count());
        stats.put("totalHotels", hotelRepository.count());
        stats.put("totalBookings", bookingRepository.count());
        stats.put("confirmedBookings", bookingRepository.findByStatus(BookingStatus.CONFIRMED).size());
        stats.put("cancelledBookings", bookingRepository.findByStatus(BookingStatus.CANCELLED).size());
        return ResponseEntity.ok(stats);
    }

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "User deleted"));
    }


    public AdminController(UserRepository userRepository, HotelRepository hotelRepository, BookingRepository bookingRepository) {
        this.userRepository = userRepository;
        this.hotelRepository = hotelRepository;
        this.bookingRepository = bookingRepository;
    }
}
