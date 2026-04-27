package com.vaskar.AirBnb.AirBnb.Dto;

import com.vaskar.AirBnb.AirBnb.Entities.HotelContactInfo;
import lombok.Data;

@Data
public class HotelDTO {
    private Long id;
    private String name;
    private String city;
    private String[] photos;
    private String[] amenities;
    private HotelContactInfo contactInfo;
    private Boolean active;
}
