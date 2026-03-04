package com.expedia.bookingservice.repository;

import com.expedia.bookingservice.entity.Hotel;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByLocation_zipcode(String zipcode);

    List<Hotel> findByLocation_CityIgnoreCaseOrLocation_Zipcode(String locationCity, String locationZipcode);



//    List<Hotel> findAll();
}