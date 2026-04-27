package com.vaskar.AirBnb.AirBnb.Repositories;

import com.vaskar.AirBnb.AirBnb.Entities.HotelEntity;
import com.vaskar.AirBnb.AirBnb.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<HotelEntity,Long> {
    List<HotelEntity> findByOwner(UserEntity user);
}
