package com.vikas.project.airBnbApp.service;


import com.vikas.project.airBnbApp.dto.HotelPriceDto;
import com.vikas.project.airBnbApp.dto.HotelSearchRequest;
import com.vikas.project.airBnbApp.entity.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories(Room room);

    Page<HotelPriceDto> searchHotels(HotelSearchRequest hotelSearchRequest);

}
