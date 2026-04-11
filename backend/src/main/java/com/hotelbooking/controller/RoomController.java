package com.hotelbooking.controller;

import com.hotelbooking.dto.RoomCategoryRequest;
import com.hotelbooking.model.RoomCategory;
import com.hotelbooking.model.User;
import com.hotelbooking.service.RoomService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rooms")

public class RoomController {

    private final RoomService roomService;

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<?> getRoomsByHotel(@PathVariable Long hotelId) {
        List<RoomCategory> rooms = roomService.getRoomsByHotel(hotelId);
        return ResponseEntity.ok(rooms.stream().map(this::toMap).collect(Collectors.toList()));
    }

    @PostMapping("/hotel/{hotelId}")
    public ResponseEntity<?> addRoom(@PathVariable Long hotelId,
                                      @RequestBody RoomCategoryRequest request,
                                      @AuthenticationPrincipal User user) {
        try {
            RoomCategory room = roomService.addRoom(hotelId, request, user);
            return ResponseEntity.ok(toMap(room));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{roomId}")
    public ResponseEntity<?> updateRoom(@PathVariable Long roomId,
                                         @RequestBody RoomCategoryRequest request,
                                         @AuthenticationPrincipal User user) {
        try {
            RoomCategory room = roomService.updateRoom(roomId, request, user);
            return ResponseEntity.ok(toMap(room));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{roomId}")
    public ResponseEntity<?> deleteRoom(@PathVariable Long roomId,
                                         @AuthenticationPrincipal User user) {
        try {
            roomService.deleteRoom(roomId, user);
            return ResponseEntity.ok(Map.of("message", "Room deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    private Map<String, Object> toMap(RoomCategory r) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", r.getId());
        map.put("name", r.getName());
        map.put("acType", r.getAcType().name());
        map.put("pricePerNight", r.getPricePerNight());
        map.put("maxPersons", r.getMaxPersons());
        map.put("totalRooms", r.getTotalRooms());
        map.put("availableRooms", r.getAvailableRooms());
        map.put("images", r.getImages());
        map.put("description", r.getDescription());
        map.put("hotelId", r.getHotel().getId());
        return map;
    }


    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }
}
