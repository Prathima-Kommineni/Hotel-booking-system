package com.hotelbooking.service;

import com.hotelbooking.dto.RoomCategoryRequest;
import com.hotelbooking.model.*;
import com.hotelbooking.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class RoomService {

    private final RoomCategoryRepository roomCategoryRepository;
    private final HotelRepository hotelRepository;

    public List<RoomCategory> getRoomsByHotel(Long hotelId) {
        return roomCategoryRepository.findByHotelId(hotelId);
    }

    public RoomCategory addRoom(Long hotelId, RoomCategoryRequest request, User owner) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        if (!hotel.getOwner().getId().equals(owner.getId()) &&
            !owner.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Not authorized");
        }

        RoomCategory room = RoomCategory.builder()
                .name(request.getName())
                .acType(AcType.valueOf(request.getAcType().toUpperCase()))
                .pricePerNight(request.getPricePerNight())
                .maxPersons(request.getMaxPersons())
                .totalRooms(request.getTotalRooms())
                .availableRooms(request.getTotalRooms())
                .images(request.getImages())
                .description(request.getDescription())
                .hotel(hotel)
                .build();

        return roomCategoryRepository.save(room);
    }

    public RoomCategory updateRoom(Long roomId, RoomCategoryRequest request, User owner) {
        RoomCategory room = roomCategoryRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        Hotel hotel = room.getHotel();
        if (!hotel.getOwner().getId().equals(owner.getId()) &&
            !owner.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Not authorized");
        }

        if (request.getName() != null) room.setName(request.getName());
        if (request.getAcType() != null) room.setAcType(AcType.valueOf(request.getAcType().toUpperCase()));
        if (request.getPricePerNight() != null) room.setPricePerNight(request.getPricePerNight());
        if (request.getMaxPersons() != null) room.setMaxPersons(request.getMaxPersons());
        if (request.getTotalRooms() != null) {
            int diff = request.getTotalRooms() - room.getTotalRooms();
            room.setTotalRooms(request.getTotalRooms());
            room.setAvailableRooms(room.getAvailableRooms() + diff);
        }
        if (request.getImages() != null) room.setImages(request.getImages());
        if (request.getDescription() != null) room.setDescription(request.getDescription());

        return roomCategoryRepository.save(room);
    }

    public void deleteRoom(Long roomId, User owner) {
        RoomCategory room = roomCategoryRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        Hotel hotel = room.getHotel();
        if (!hotel.getOwner().getId().equals(owner.getId()) &&
            !owner.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Not authorized");
        }

        roomCategoryRepository.delete(room);
    }


    public RoomService(RoomCategoryRepository roomCategoryRepository, HotelRepository hotelRepository) {
        this.roomCategoryRepository = roomCategoryRepository;
        this.hotelRepository = hotelRepository;
    }
}
