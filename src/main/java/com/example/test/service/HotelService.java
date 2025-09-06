package com.example.test.service;

import com.example.test.dto.hotel.HotelDto;
import reactor.core.publisher.Mono;

public interface HotelService {
    Mono<HotelDto> importHotelByIdAndLang(Long id, String lang);
}
