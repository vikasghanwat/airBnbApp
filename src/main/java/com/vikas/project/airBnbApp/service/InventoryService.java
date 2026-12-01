package com.vikas.project.airBnbApp.service;


import com.vikas.project.airBnbApp.dto.HotelPriceDto;
import com.vikas.project.airBnbApp.dto.HotelSearchRequest;
import com.vikas.project.airBnbApp.dto.InventoryDto;
import com.vikas.project.airBnbApp.dto.UpdateInventoryRequestDto;
import com.vikas.project.airBnbApp.entity.Room;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories(Room room);

    Page<HotelPriceDto> searchHotels(HotelSearchRequest hotelSearchRequest);

    List<InventoryDto> getAllInventoryByRoom(Long roomId);

    void updateInventory(Long roomId, UpdateInventoryRequestDto updateInventoryRequestDto);
}
