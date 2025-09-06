package com.example.test.service.impl;

import com.example.test.client.CupidApiClient;
import com.example.test.dto.hotel.HotelDto;
import com.example.test.entity.Hotel;
import com.example.test.mapper.HotelMapper;
import com.example.test.repository.HotelRepository;
import com.example.test.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final CupidApiClient cupidApiClient;
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;
    @Override
    public Mono<HotelDto> importHotelByIdAndLang(Long id, String lang) {
        return cupidApiClient.fetchHotelById(id, lang)
        .flatMap(response -> {
            if (response == null) {
                return Mono.empty();
            }

            return Mono.fromCallable(() -> {
                Hotel newHotelData = hotelMapper.toEntity(response, lang);

                if (newHotelData == null) {
                    throw new IllegalStateException("HotelMapper returned null for response=" + response);
                }

                Hotel hotel = hotelRepository
                        .findByHotelIdAndCupidId(newHotelData.getHotelId(), newHotelData.getCupidId())
                        .map(existing -> {
                            hotelMapper.updateHotelFromEntity(newHotelData, existing);
                            return existing;
                        })
                        .orElse(newHotelData);

                Hotel saved = hotelRepository.save(hotel);
                return hotelMapper.toDto(saved);
            }).subscribeOn(Schedulers.boundedElastic());
        });
    }
}
