package com.hotelbooking.service;

import com.hotelbooking.dto.HotelRequest;
import com.hotelbooking.model.*;
import com.hotelbooking.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service

@Transactional(readOnly = true)
public class HotelService {

    private final HotelRepository hotelRepository;
    private final RoomCategoryRepository roomCategoryRepository;
    private final AmenityRepository amenityRepository;

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
    }

    public List<Hotel> searchHotels(String location, Double minPrice, Double maxPrice,
                                     Double minRating, Integer persons, String category,
                                     String acType) {
        List<Hotel> hotels = hotelRepository.searchHotels(location, minRating);

        // Filter by room criteria
        if (minPrice != null || maxPrice != null || persons != null ||
            category != null || acType != null) {
            hotels = hotels.stream().filter(hotel -> {
                List<RoomCategory> rooms = roomCategoryRepository.findByHotelId(hotel.getId());
                return rooms.stream().anyMatch(room -> {
                    boolean match = true;
                    if (minPrice != null) match = match && room.getPricePerNight() >= minPrice;
                    if (maxPrice != null) match = match && room.getPricePerNight() <= maxPrice;
                    if (persons != null) match = match && room.getMaxPersons() >= persons;
                    if (category != null) match = match && room.getName().equalsIgnoreCase(category);
                    if (acType != null) match = match && room.getAcType().name().equalsIgnoreCase(acType);
                    if (room.getAvailableRooms() <= 0) match = false;
                    return match;
                });
            }).collect(Collectors.toList());
        }

        return hotels;
    }

    @Transactional
    public Hotel createHotel(HotelRequest request, User owner) {
        Hotel hotel = Hotel.builder()
                .name(request.getName())
                .location(request.getLocation())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .rating(0.0)
                .owner(owner)
                .build();
        return hotelRepository.save(hotel);
    }

    public Hotel updateHotel(Long id, HotelRequest request, User owner) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        if (!hotel.getOwner().getId().equals(owner.getId()) &&
            !owner.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Not authorized to update this hotel");
        }

        hotel.setName(request.getName());
        hotel.setLocation(request.getLocation());
        hotel.setDescription(request.getDescription());
        if (request.getImageUrl() != null) hotel.setImageUrl(request.getImageUrl());

        return hotelRepository.save(hotel);
    }

    public void deleteHotel(Long id, User user) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        if (!hotel.getOwner().getId().equals(user.getId()) &&
            !user.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Not authorized to delete this hotel");
        }

        hotelRepository.delete(hotel);
    }

    public List<Hotel> getHotelsByOwner(Long ownerId) {
        return hotelRepository.findByOwnerId(ownerId);
    }

    public List<String> getAllLocations() {
        return hotelRepository.findAllLocations();
    }


    public HotelService(HotelRepository hotelRepository, RoomCategoryRepository roomCategoryRepository, AmenityRepository amenityRepository) {
        this.hotelRepository = hotelRepository;
        this.roomCategoryRepository = roomCategoryRepository;
        this.amenityRepository = amenityRepository;
    }
}
