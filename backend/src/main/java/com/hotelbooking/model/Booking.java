package com.hotelbooking.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
    
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_category_id", nullable = false)
    private RoomCategory roomCategory;

    @Column(nullable = false)
    private String guestName;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    private String idProofUrl;

    @Column(nullable = false)
    private LocalDate checkIn;

    @Column(nullable = false)
    private LocalDate checkOut;

    @Column(nullable = false)
    private Integer numPersons;

    @Column(nullable = false)
    private Double totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
        private BookingStatus status = BookingStatus.CONFIRMED;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }


    public Booking() {
    }

    public Booking(Long id, User user, Hotel hotel, RoomCategory roomCategory, String guestName, String email, String phone, String idProofUrl, LocalDate checkIn, LocalDate checkOut, Integer numPersons, Double totalPrice, BookingStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.hotel = hotel;
        this.roomCategory = roomCategory;
        this.guestName = guestName;
        this.email = email;
        this.phone = phone;
        this.idProofUrl = idProofUrl;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.numPersons = numPersons;
        this.totalPrice = totalPrice;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public RoomCategory getRoomCategory() {
        return roomCategory;
    }

    public void setRoomCategory(RoomCategory roomCategory) {
        this.roomCategory = roomCategory;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getIdProofUrl() {
        return idProofUrl;
    }

    public void setIdProofUrl(String idProofUrl) {
        this.idProofUrl = idProofUrl;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    public Integer getNumPersons() {
        return numPersons;
    }

    public void setNumPersons(Integer numPersons) {
        this.numPersons = numPersons;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static BookingBuilder builder() {
        return new BookingBuilder();
    }

    public static class BookingBuilder {
        private Long id;
        private User user;
        private Hotel hotel;
        private RoomCategory roomCategory;
        private String guestName;
        private String email;
        private String phone;
        private String idProofUrl;
        private LocalDate checkIn;
        private LocalDate checkOut;
        private Integer numPersons;
        private Double totalPrice;
        private BookingStatus status;
        private LocalDateTime createdAt;

        public BookingBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public BookingBuilder user(User user) {
            this.user = user;
            return this;
        }

        public BookingBuilder hotel(Hotel hotel) {
            this.hotel = hotel;
            return this;
        }

        public BookingBuilder roomCategory(RoomCategory roomCategory) {
            this.roomCategory = roomCategory;
            return this;
        }

        public BookingBuilder guestName(String guestName) {
            this.guestName = guestName;
            return this;
        }

        public BookingBuilder email(String email) {
            this.email = email;
            return this;
        }

        public BookingBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public BookingBuilder idProofUrl(String idProofUrl) {
            this.idProofUrl = idProofUrl;
            return this;
        }

        public BookingBuilder checkIn(LocalDate checkIn) {
            this.checkIn = checkIn;
            return this;
        }

        public BookingBuilder checkOut(LocalDate checkOut) {
            this.checkOut = checkOut;
            return this;
        }

        public BookingBuilder numPersons(Integer numPersons) {
            this.numPersons = numPersons;
            return this;
        }

        public BookingBuilder totalPrice(Double totalPrice) {
            this.totalPrice = totalPrice;
            return this;
        }

        public BookingBuilder status(BookingStatus status) {
            this.status = status;
            return this;
        }

        public BookingBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Booking build() {
            return new Booking(id, user, hotel, roomCategory, guestName, email, phone, idProofUrl, checkIn, checkOut, numPersons, totalPrice, status, createdAt);
        }
    }
}
