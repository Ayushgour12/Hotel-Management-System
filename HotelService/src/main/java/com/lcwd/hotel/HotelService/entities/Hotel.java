package com.lcwd.hotel.HotelService.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Setter;

@Entity

@Data

public class Hotel {

    @Id
    private String id;
    private String name;
    private String location;
    private String about;

}
