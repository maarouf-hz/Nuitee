package com.example.test.service;

import com.example.test.dto.hotel.HotelDto;

public interface HotelService {
    HotelDto importHotelByIdAndLang(Long id, String lang);
    HotelDto getHotelFromDb(Long id, String lang);
}
