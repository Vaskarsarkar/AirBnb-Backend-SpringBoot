package com.vaskar.AirBnb.AirBnb.Repositories;

import com.vaskar.AirBnb.AirBnb.Entities.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<RoomEntity,Long> {
}
