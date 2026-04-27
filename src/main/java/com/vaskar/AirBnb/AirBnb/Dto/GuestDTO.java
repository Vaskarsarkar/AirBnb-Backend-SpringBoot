package com.vaskar.AirBnb.AirBnb.Dto;

import com.vaskar.AirBnb.AirBnb.Enums.Gender;
import lombok.Data;

@Data
public class GuestDTO {
    private Long id;
    private String name;
    private Gender gender;
    private Integer age;
}
