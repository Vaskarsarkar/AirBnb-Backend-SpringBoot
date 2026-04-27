package com.vaskar.AirBnb.AirBnb.Service.Interfaces;

import com.vaskar.AirBnb.AirBnb.Dto.ProfileUpdateRequestDTO;
import com.vaskar.AirBnb.AirBnb.Dto.UserDTO;
import com.vaskar.AirBnb.AirBnb.Entities.UserEntity;

public interface UserService {
    UserEntity getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDTO profileUpdateRequestDto);

    UserDTO getMyProfile();
}
