package com.hotelbooking.dto;

import jakarta.validation.constraints.*;

   
public class ReviewRequest {
    @NotNull(message = "Hotel ID is required")
    private Long hotelId;

    @NotNull(message = "Rating is required")
    @Min(1) @Max(5)
    private Integer rating;

    private String comment;


    public ReviewRequest() {
    }

    public ReviewRequest(Long hotelId, Integer rating, String comment) {
        this.hotelId = hotelId;
        this.rating = rating;
        this.comment = comment;
    }

    public Long getHotelId() {
        return hotelId;
    }

    public void setHotelId(Long hotelId) {
        this.hotelId = hotelId;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
