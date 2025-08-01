package com.lcwd.hotel.HotelService.service;

import com.lcwd.hotel.HotelService.entities.Hotel;

import java.util.List;

public interface HotelService {

    //create
    Hotel create(Hotel hotel);

    //get
    List<Hotel> getAll();

    //getbyid

    Hotel get(String id);
}
