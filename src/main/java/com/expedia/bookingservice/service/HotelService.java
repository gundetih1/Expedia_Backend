package com.expedia.bookingservice.service;

import com.expedia.bookingservice.entity.Hotel;
import com.expedia.bookingservice.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;
//    private final HotelService hotelService;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
//        this.hotelService = hotelService;
    }


    public List<Hotel> getAllHotels(){
        return hotelRepository.findAll();


    }

    public Hotel addHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public List<Hotel> addHotels(List<Hotel> hotels){
        return  hotelRepository.saveAll(hotels);
    }

    public List<Hotel> getAllHotelsByZipcode(String zipcode){
        return hotelRepository.findByLocation_zipcode(zipcode);
    }

    public List<Hotel> searchHotels(String keyword){
        return hotelRepository.findByLocation_CityIgnoreCaseOrLocation_Zipcode(keyword,keyword);
    }
}