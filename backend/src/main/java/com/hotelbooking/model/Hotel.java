package com.hotelbooking.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "hotels")
    
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Double rating;

    private String imageUrl;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "owner_id")
    private User owner;

    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RoomCategory> roomCategories;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "hotel_amenities",
        joinColumns = @JoinColumn(name = "hotel_id"),
        inverseJoinColumns = @JoinColumn(name = "amenity_id")
    )
    private List<Amenity> amenities;

    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews;


    public Hotel() {
    }

    public Hotel(Long id, String name, String location, String description, Double rating, String imageUrl, User owner, List<RoomCategory> roomCategories, List<Amenity> amenities, List<Review> reviews) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.rating = rating;
        this.imageUrl = imageUrl;
        this.owner = owner;
        this.roomCategories = roomCategories;
        this.amenities = amenities;
        this.reviews = reviews;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public List<RoomCategory> getRoomCategories() {
        return roomCategories;
    }

    public void setRoomCategories(List<RoomCategory> roomCategories) {
        this.roomCategories = roomCategories;
    }

    public List<Amenity> getAmenities() {
        return amenities;
    }

    public void setAmenities(List<Amenity> amenities) {
        this.amenities = amenities;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public static HotelBuilder builder() {
        return new HotelBuilder();
    }

    public static class HotelBuilder {
        private Long id;
        private String name;
        private String location;
        private String description;
        private Double rating;
        private String imageUrl;
        private User owner;
        private List<RoomCategory> roomCategories;
        private List<Amenity> amenities;
        private List<Review> reviews;

        public HotelBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public HotelBuilder name(String name) {
            this.name = name;
            return this;
        }

        public HotelBuilder location(String location) {
            this.location = location;
            return this;
        }

        public HotelBuilder description(String description) {
            this.description = description;
            return this;
        }

        public HotelBuilder rating(Double rating) {
            this.rating = rating;
            return this;
        }

        public HotelBuilder imageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }

        public HotelBuilder owner(User owner) {
            this.owner = owner;
            return this;
        }

        public HotelBuilder roomCategories(List<RoomCategory> roomCategories) {
            this.roomCategories = roomCategories;
            return this;
        }

        public HotelBuilder amenities(List<Amenity> amenities) {
            this.amenities = amenities;
            return this;
        }

        public HotelBuilder reviews(List<Review> reviews) {
            this.reviews = reviews;
            return this;
        }

        public Hotel build() {
            return new Hotel(id, name, location, description, rating, imageUrl, owner, roomCategories, amenities, reviews);
        }
    }
}
