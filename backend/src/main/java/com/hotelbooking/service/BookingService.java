package com.hotelbooking.service;

import com.hotelbooking.dto.BookingRequest;
import com.hotelbooking.model.*;
import com.hotelbooking.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service

public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomCategoryRepository roomCategoryRepository;
    private final HotelRepository hotelRepository;

    @Transactional
    public Booking createBooking(BookingRequest request, User user, String idProofUrl) {
        RoomCategory room = roomCategoryRepository.findById(request.getRoomCategoryId())
                .orElseThrow(() -> new RuntimeException("Room category not found"));

        Hotel hotel = hotelRepository.findById(request.getHotelId())
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        if (room.getAvailableRooms() <= 0) {
            throw new RuntimeException("No rooms available in this category");
        }

        if (request.getNumPersons() > room.getMaxPersons()) {
            throw new RuntimeException("Number of persons exceeds room capacity (" + room.getMaxPersons() + ")");
        }

        if (request.getCheckOut().isBefore(request.getCheckIn()) ||
            request.getCheckOut().isEqual(request.getCheckIn())) {
            throw new RuntimeException("Check-out date must be after check-in date");
        }

        long nights = ChronoUnit.DAYS.between(request.getCheckIn(), request.getCheckOut());
        double totalPrice = room.getPricePerNight() * nights;

        // Decrease available rooms
        room.setAvailableRooms(room.getAvailableRooms() - 1);
        roomCategoryRepository.save(room);

        Booking booking = Booking.builder()
                .user(user)
                .hotel(hotel)
                .roomCategory(room)
                .guestName(request.getGuestName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .idProofUrl(idProofUrl)
                .checkIn(request.getCheckIn())
                .checkOut(request.getCheckOut())
                .numPersons(request.getNumPersons())
                .totalPrice(totalPrice)
                .status(BookingStatus.CONFIRMED)
                .build();

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    public List<Booking> getBookingsByHotel(Long hotelId) {
        return bookingRepository.findByHotelId(hotelId);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Transactional
    public Booking cancelBooking(Long bookingId, User user) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getUser().getId().equals(user.getId()) &&
            !user.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Not authorized to cancel this booking");
        }

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);

        // Restore available rooms
        RoomCategory room = booking.getRoomCategory();
        room.setAvailableRooms(room.getAvailableRooms() + 1);
        roomCategoryRepository.save(room);

        return bookingRepository.save(booking);
    }

    public double calculatePrice(Long roomCategoryId, String checkIn, String checkOut) {
        RoomCategory room = roomCategoryRepository.findById(roomCategoryId)
                .orElseThrow(() -> new RuntimeException("Room category not found"));
        java.time.LocalDate in = java.time.LocalDate.parse(checkIn);
        java.time.LocalDate out = java.time.LocalDate.parse(checkOut);
        long nights = ChronoUnit.DAYS.between(in, out);
        return room.getPricePerNight() * nights;
    }


    public BookingService(BookingRepository bookingRepository, RoomCategoryRepository roomCategoryRepository, HotelRepository hotelRepository) {
        this.bookingRepository = bookingRepository;
        this.roomCategoryRepository = roomCategoryRepository;
        this.hotelRepository = hotelRepository;
    }
}
