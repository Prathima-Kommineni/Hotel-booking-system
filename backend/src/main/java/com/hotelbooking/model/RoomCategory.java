package com.hotelbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "room_categories")
    
public class RoomCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // Deluxe, Royal, Standard, Suite, etc.

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AcType acType;

    @Column(nullable = false)
    private Double pricePerNight;

    @Column(nullable = false)
    private Integer maxPersons;

    @Column(nullable = false)
    private Integer totalRooms;

    @Column(nullable = false)
    private Integer availableRooms;

    @Column(columnDefinition = "TEXT")
    private String images; // comma-separated image URLs

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;


    public RoomCategory() {
    }

    public RoomCategory(Long id, String name, AcType acType, Double pricePerNight, Integer maxPersons, Integer totalRooms, Integer availableRooms, String images, String description, Hotel hotel) {
        this.id = id;
        this.name = name;
        this.acType = acType;
        this.pricePerNight = pricePerNight;
        this.maxPersons = maxPersons;
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.images = images;
        this.description = description;
        this.hotel = hotel;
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

    public AcType getAcType() {
        return acType;
    }

    public void setAcType(AcType acType) {
        this.acType = acType;
    }

    public Double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(Double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public Integer getMaxPersons() {
        return maxPersons;
    }

    public void setMaxPersons(Integer maxPersons) {
        this.maxPersons = maxPersons;
    }

    public Integer getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(Integer totalRooms) {
        this.totalRooms = totalRooms;
    }

    public Integer getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(Integer availableRooms) {
        this.availableRooms = availableRooms;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public static RoomCategoryBuilder builder() {
        return new RoomCategoryBuilder();
    }

    public static class RoomCategoryBuilder {
        private Long id;
        private String name;
        private AcType acType;
        private Double pricePerNight;
        private Integer maxPersons;
        private Integer totalRooms;
        private Integer availableRooms;
        private String images;
        private String description;
        private Hotel hotel;

        public RoomCategoryBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public RoomCategoryBuilder name(String name) {
            this.name = name;
            return this;
        }

        public RoomCategoryBuilder acType(AcType acType) {
            this.acType = acType;
            return this;
        }

        public RoomCategoryBuilder pricePerNight(Double pricePerNight) {
            this.pricePerNight = pricePerNight;
            return this;
        }

        public RoomCategoryBuilder maxPersons(Integer maxPersons) {
            this.maxPersons = maxPersons;
            return this;
        }

        public RoomCategoryBuilder totalRooms(Integer totalRooms) {
            this.totalRooms = totalRooms;
            return this;
        }

        public RoomCategoryBuilder availableRooms(Integer availableRooms) {
            this.availableRooms = availableRooms;
            return this;
        }

        public RoomCategoryBuilder images(String images) {
            this.images = images;
            return this;
        }

        public RoomCategoryBuilder description(String description) {
            this.description = description;
            return this;
        }

        public RoomCategoryBuilder hotel(Hotel hotel) {
            this.hotel = hotel;
            return this;
        }

        public RoomCategory build() {
            return new RoomCategory(id, name, acType, pricePerNight, maxPersons, totalRooms, availableRooms, images, description, hotel);
        }
    }
}
