package com.hotelbooking.dto;


   
public class RoomCategoryRequest {
    private String name;
    private String acType; // AC or NON_AC
    private Double pricePerNight;
    private Integer maxPersons;
    private Integer totalRooms;
    private String images;
    private String description;


    public RoomCategoryRequest() {
    }

    public RoomCategoryRequest(String name, String acType, Double pricePerNight, Integer maxPersons, Integer totalRooms, String images, String description) {
        this.name = name;
        this.acType = acType;
        this.pricePerNight = pricePerNight;
        this.maxPersons = maxPersons;
        this.totalRooms = totalRooms;
        this.images = images;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAcType() {
        return acType;
    }

    public void setAcType(String acType) {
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
}
