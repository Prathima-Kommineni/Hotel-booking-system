package com.hotelbooking.repository;

import com.hotelbooking.model.RoomCategory;
import com.hotelbooking.model.AcType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomCategoryRepository extends JpaRepository<RoomCategory, Long> {
    List<RoomCategory> findByHotelId(Long hotelId);
    List<RoomCategory> findByHotelIdAndAcType(Long hotelId, AcType acType);
    List<RoomCategory> findByHotelIdAndPricePerNightBetween(Long hotelId, Double minPrice, Double maxPrice);
}
