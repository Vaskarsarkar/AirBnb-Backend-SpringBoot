package com.vaskar.AirBnb.AirBnb.Service.Interfaces;

import com.aman.AirBnb.AirBnb.Dto.*;
import com.vaskar.AirBnb.AirBnb.Dto.HotelPriceDTO;
import com.vaskar.AirBnb.AirBnb.Dto.HotelSearchRequest;
import com.vaskar.AirBnb.AirBnb.Dto.InventoryDTO;
import com.vaskar.AirBnb.AirBnb.Dto.UpdateInventoryRequestDTO;
import com.vaskar.AirBnb.AirBnb.Entities.RoomEntity;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {
    void initializeRoomForAYear(RoomEntity room);

    void deleteAllInventories(RoomEntity room);

    Page<HotelPriceDTO> searchHotels(HotelSearchRequest hotelSearchRequest);

    List<InventoryDTO> getAllInventoryByRoom(Long roomId);

    void updateInventory(Long roomId, UpdateInventoryRequestDTO updateInventoryRequestDto);
}
