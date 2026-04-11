package com.hotelbooking.repository;

import com.hotelbooking.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    List<Hotel> findByLocationContainingIgnoreCase(String location);

    List<Hotel> findByOwnerId(Long ownerId);

    @Query("SELECT h FROM Hotel h WHERE " +
           "(:location IS NULL OR LOWER(h.location) LIKE LOWER(CONCAT('%',:location,'%'))) AND " +
           "(:minRating IS NULL OR h.rating >= :minRating)")
    List<Hotel> searchHotels(@Param("location") String location,
                             @Param("minRating") Double minRating);

    @Query("SELECT DISTINCT h.location FROM Hotel h ORDER BY h.location")
    List<String> findAllLocations();
}
