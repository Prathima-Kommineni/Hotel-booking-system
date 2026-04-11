package com.hotelbooking.config;

import com.hotelbooking.model.*;
import com.hotelbooking.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component

public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final HotelRepository hotelRepository;
    private final RoomCategoryRepository roomCategoryRepository;
    private final AmenityRepository amenityRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return; // already seeded

        // Create Admin
        User admin = userRepository.save(User.builder()
                .name("Admin")
                .email("admin@hotel.com")
                .mobile("9999999999")
                .password(passwordEncoder.encode("admin123"))
                .userId("admin001")
                .role(Role.ADMIN)
                .build());

        // Create Hotel Owner
        User owner = userRepository.save(User.builder()
                .name("Raj Kumar")
                .email("owner@hotel.com")
                .mobile("9888888888")
                .password(passwordEncoder.encode("owner123"))
                .userId("owner001")
                .role(Role.OWNER)
                .build());

        // Create a regular user
        userRepository.save(User.builder()
                .name("John Doe")
                .email("user@hotel.com")
                .mobile("9777777777")
                .password(passwordEncoder.encode("user123"))
                .userId("user001")
                .role(Role.USER)
                .build());

        // Create Amenities
        List<Amenity> amenities = Arrays.asList(
                Amenity.builder().name("Free WiFi").icon("wifi").build(),
                Amenity.builder().name("Swimming Pool").icon("pool").build(),
                Amenity.builder().name("Spa").icon("spa").build(),
                Amenity.builder().name("Gym").icon("fitness_center").build(),
                Amenity.builder().name("Restaurant").icon("restaurant").build(),
                Amenity.builder().name("Parking").icon("local_parking").build(),
                Amenity.builder().name("Room Service").icon("room_service").build(),
                Amenity.builder().name("Bar").icon("local_bar").build(),
                Amenity.builder().name("Laundry").icon("local_laundry_service").build(),
                Amenity.builder().name("Airport Shuttle").icon("airport_shuttle").build()
        );
        amenityRepository.saveAll(amenities);

        // Hotel 1
        Hotel hotel1 = hotelRepository.save(Hotel.builder()
                .name("The Grand Palace")
                .location("Mumbai")
                .description("Experience luxury at The Grand Palace, a 5-star hotel located in the heart of Mumbai. Stunning sea views, world-class dining, and exceptional service await you.")
                .rating(4.5)
                .imageUrl("https://images.unsplash.com/photo-1566073771259-6a8506099945?w=800")
                .owner(owner)
                .amenities(amenities.subList(0, 7))
                .build());

        roomCategoryRepository.saveAll(Arrays.asList(
                RoomCategory.builder().name("Standard").acType(AcType.AC).pricePerNight(3500.0)
                        .maxPersons(2).totalRooms(20).availableRooms(15)
                        .description("Comfortable standard room with city view")
                        .images("https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=600")
                        .hotel(hotel1).build(),
                RoomCategory.builder().name("Deluxe").acType(AcType.AC).pricePerNight(6000.0)
                        .maxPersons(3).totalRooms(15).availableRooms(10)
                        .description("Spacious deluxe room with sea view and premium amenities")
                        .images("https://images.unsplash.com/photo-1590490360182-c33d955f2c5e?w=600")
                        .hotel(hotel1).build(),
                RoomCategory.builder().name("Royal Suite").acType(AcType.AC).pricePerNight(12000.0)
                        .maxPersons(4).totalRooms(5).availableRooms(3)
                        .description("Luxurious royal suite with private balcony and jacuzzi")
                        .images("https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=600")
                        .hotel(hotel1).build(),
                RoomCategory.builder().name("Standard").acType(AcType.NON_AC).pricePerNight(2000.0)
                        .maxPersons(2).totalRooms(10).availableRooms(8)
                        .description("Budget-friendly non-AC room with essential amenities")
                        .images("https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?w=600")
                        .hotel(hotel1).build()
        ));

        // Hotel 2
        Hotel hotel2 = hotelRepository.save(Hotel.builder()
                .name("Hilltop Retreat")
                .location("Ooty")
                .description("Nestled in the Nilgiri Hills, Hilltop Retreat offers a peaceful escape with breathtaking mountain views, lush gardens, and warm hospitality.")
                .rating(4.2)
                .imageUrl("https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?w=800")
                .owner(owner)
                .amenities(amenities.subList(0, 5))
                .build());

        roomCategoryRepository.saveAll(Arrays.asList(
                RoomCategory.builder().name("Standard").acType(AcType.NON_AC).pricePerNight(2500.0)
                        .maxPersons(2).totalRooms(15).availableRooms(12)
                        .description("Cozy room with mountain views")
                        .images("https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=600")
                        .hotel(hotel2).build(),
                RoomCategory.builder().name("Deluxe").acType(AcType.NON_AC).pricePerNight(4500.0)
                        .maxPersons(3).totalRooms(10).availableRooms(7)
                        .description("Deluxe cottage with fireplace and valley view")
                        .images("https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=600")
                        .hotel(hotel2).build(),
                RoomCategory.builder().name("Royal Suite").acType(AcType.NON_AC).pricePerNight(8000.0)
                        .maxPersons(4).totalRooms(3).availableRooms(2)
                        .description("Premium suite with private garden and panoramic views")
                        .images("https://images.unsplash.com/photo-1591088398332-8a7791972843?w=600")
                        .hotel(hotel2).build()
        ));

        // Hotel 3
        Hotel hotel3 = hotelRepository.save(Hotel.builder()
                .name("Seaside Paradise")
                .location("Goa")
                .description("A beachfront paradise in Goa with vibrant nightlife, water sports, and pristine beaches just steps away.")
                .rating(4.7)
                .imageUrl("https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800")
                .owner(owner)
                .amenities(amenities)
                .build());

        roomCategoryRepository.saveAll(Arrays.asList(
                RoomCategory.builder().name("Standard").acType(AcType.AC).pricePerNight(4000.0)
                        .maxPersons(2).totalRooms(25).availableRooms(20)
                        .description("Beach-facing standard room")
                        .images("https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=600")
                        .hotel(hotel3).build(),
                RoomCategory.builder().name("Deluxe").acType(AcType.AC).pricePerNight(7500.0)
                        .maxPersons(3).totalRooms(15).availableRooms(10)
                        .description("Luxury beach villa with private pool")
                        .images("https://images.unsplash.com/photo-1602002418816-5c0aeef426aa?w=600")
                        .hotel(hotel3).build(),
                RoomCategory.builder().name("Royal Suite").acType(AcType.AC).pricePerNight(15000.0)
                        .maxPersons(5).totalRooms(5).availableRooms(4)
                        .description("Ultra-luxury beachfront suite with butler service")
                        .images("https://images.unsplash.com/photo-1596394516093-501ba68a0ba6?w=600")
                        .hotel(hotel3).build()
        ));

        // Hotel 4
        Hotel hotel4 = hotelRepository.save(Hotel.builder()
                .name("Heritage Haveli")
                .location("Jaipur")
                .description("Step into royal Rajasthan at Heritage Haveli. Experience traditional architecture, cultural performances, and authentic Rajasthani cuisine.")
                .rating(4.3)
                .imageUrl("https://images.unsplash.com/photo-1551882547-ff40c63fe5fa?w=800")
                .owner(owner)
                .amenities(amenities.subList(0, 6))
                .build());

        roomCategoryRepository.saveAll(Arrays.asList(
                RoomCategory.builder().name("Standard").acType(AcType.AC).pricePerNight(3000.0)
                        .maxPersons(2).totalRooms(20).availableRooms(16)
                        .description("Heritage-style room with traditional decor")
                        .images("https://images.unsplash.com/photo-1566665797739-1674de7a421a?w=600")
                        .hotel(hotel4).build(),
                RoomCategory.builder().name("Deluxe").acType(AcType.AC).pricePerNight(5500.0)
                        .maxPersons(3).totalRooms(10).availableRooms(8)
                        .description("Royal deluxe room with courtyard access")
                        .images("https://images.unsplash.com/photo-1590490360182-c33d955f2c5e?w=600")
                        .hotel(hotel4).build(),
                RoomCategory.builder().name("Royal Suite").acType(AcType.AC).pricePerNight(10000.0)
                        .maxPersons(4).totalRooms(4).availableRooms(3)
                        .description("Maharaja suite with gold leaf interiors")
                        .images("https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=600")
                        .hotel(hotel4).build(),
                RoomCategory.builder().name("Standard").acType(AcType.NON_AC).pricePerNight(1800.0)
                        .maxPersons(2).totalRooms(10).availableRooms(9)
                        .description("Budget heritage room")
                        .images("https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?w=600")
                        .hotel(hotel4).build()
        ));

        // Hotel 5
        Hotel hotel5 = hotelRepository.save(Hotel.builder()
                .name("Snow Peak Lodge")
                .location("Manali")
                .description("A cozy mountain lodge in Manali surrounded by snow-capped peaks, pine forests, and adventure activities.")
                .rating(4.0)
                .imageUrl("https://images.unsplash.com/photo-1445019980597-93fa8acb246c?w=800")
                .owner(owner)
                .amenities(amenities.subList(0, 4))
                .build());

        roomCategoryRepository.saveAll(Arrays.asList(
                RoomCategory.builder().name("Standard").acType(AcType.NON_AC).pricePerNight(2200.0)
                        .maxPersons(2).totalRooms(20).availableRooms(18)
                        .description("Warm room with valley view")
                        .images("https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=600")
                        .hotel(hotel5).build(),
                RoomCategory.builder().name("Deluxe").acType(AcType.NON_AC).pricePerNight(4000.0)
                        .maxPersons(3).totalRooms(10).availableRooms(8)
                        .description("Premium wooden cabin with fireplace")
                        .images("https://images.unsplash.com/photo-1578683010236-d716f9a3f461?w=600")
                        .hotel(hotel5).build(),
                RoomCategory.builder().name("Royal Suite").acType(AcType.NON_AC).pricePerNight(7000.0)
                        .maxPersons(4).totalRooms(3).availableRooms(2)
                        .description("Luxury chalet with hot tub and mountain panorama")
                        .images("https://images.unsplash.com/photo-1591088398332-8a7791972843?w=600")
                        .hotel(hotel5).build()
        ));

        // Hotel 6
        Hotel hotel6 = hotelRepository.save(Hotel.builder()
                .name("Backwater Bliss")
                .location("Kerala")
                .description("Float through Kerala's enchanting backwaters at Backwater Bliss. Houseboat stays, Ayurvedic spa, and tropical cuisine.")
                .rating(4.6)
                .imageUrl("https://images.unsplash.com/photo-1571896349842-33c89424de2d?w=800")
                .owner(owner)
                .amenities(amenities.subList(0, 8))
                .build());

        roomCategoryRepository.saveAll(Arrays.asList(
                RoomCategory.builder().name("Standard").acType(AcType.AC).pricePerNight(3200.0)
                        .maxPersons(2).totalRooms(18).availableRooms(14)
                        .description("Lakeside standard room")
                        .images("https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=600")
                        .hotel(hotel6).build(),
                RoomCategory.builder().name("Deluxe").acType(AcType.AC).pricePerNight(5800.0)
                        .maxPersons(3).totalRooms(10).availableRooms(7)
                        .description("Houseboat-style deluxe room")
                        .images("https://images.unsplash.com/photo-1602002418816-5c0aeef426aa?w=600")
                        .hotel(hotel6).build(),
                RoomCategory.builder().name("Royal Suite").acType(AcType.AC).pricePerNight(11000.0)
                        .maxPersons(4).totalRooms(4).availableRooms(3)
                        .description("Premium waterfront suite with Ayurvedic wellness package")
                        .images("https://images.unsplash.com/photo-1596394516093-501ba68a0ba6?w=600")
                        .hotel(hotel6).build()
        ));

        System.out.println("=== Database seeded successfully! ===");
        System.out.println("Admin: admin@hotel.com / admin123");
        System.out.println("Owner: owner@hotel.com / owner123");
        System.out.println("User:  user@hotel.com / user123");
    }


    public DataSeeder(UserRepository userRepository, HotelRepository hotelRepository, RoomCategoryRepository roomCategoryRepository, AmenityRepository amenityRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.hotelRepository = hotelRepository;
        this.roomCategoryRepository = roomCategoryRepository;
        this.amenityRepository = amenityRepository;
        this.passwordEncoder = passwordEncoder;
    }
}
