package com.expedia.bookingservice.controller;

import com.expedia.bookingservice.entity.Hotel;
import com.expedia.bookingservice.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/hotels")
public class HotelController {

//    @Autowired
    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping
    public List<Hotel> getAllHotels(){
//        System.out.println("Gethotels controller");
        return hotelService.getAllHotels();
    }

//    @PostMapping
//    public Hotel addHotel(@RequestBody Hotel hotel){
//        return hotelService.addHotel(hotel);
//    }

    @PostMapping
    public List<Hotel> addHotels(@RequestBody List<Hotel> hotels){
        return hotelService.addHotels(hotels);
    }

    @GetMapping("/{zipcode}")
    public List<Hotel> getAllHotelsByZipcode(@PathVariable String zipcode){
        return hotelService.getAllHotelsByZipcode(zipcode);
    }

    @GetMapping("/search")
    public List<Hotel> searchHotels(@RequestParam String keyword){
        System.out.println("Hello world");
        return hotelService.searchHotels(keyword);
    }
}