package com.example.test.service;

import com.example.test.dto.hotel.HotelDto;
import com.example.test.entity.Hotel;
import com.fasterxml.jackson.core.JsonProcessingException;

public interface HotelService {
    HotelDto importHotelByIdAndLang(Long id, String lang);
    HotelDto getHotelFromDb(Long id, String lang);
}
