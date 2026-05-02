package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    // Add Hotel
    public String addHotel(Hotel hotel) {
        if (hotel.getHotelId() == null) {
            return "Hotel ID must not be null";
        }

        hotelRepository.save(hotel);
        return "Hotel added successfully";
    }

    // Update Hotel
    public String updateHotel(Long id, Hotel hotel) {
        Hotel existingHotel = hotelRepository.findById(id).orElse(null);

        if (existingHotel == null) {
            return "Hotel not found";
        }

        existingHotel.setName(hotel.getName());
        existingHotel.setDate(hotel.getDate());
        existingHotel.setStatus(hotel.getStatus());
        existingHotel.setLocation(hotel.getLocation());
        existingHotel.setPrice(hotel.getPrice());

        hotelRepository.save(existingHotel);
        return "Hotel updated successfully";
    }
}