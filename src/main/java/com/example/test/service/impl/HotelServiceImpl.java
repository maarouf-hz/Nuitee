package com.example.test.service.impl;

import com.example.test.client.CupidApiClient;
import com.example.test.dto.hotel.HotelDto;
import com.example.test.entity.Hotel;
import com.example.test.entity.HotelTranslation;
import com.example.test.mapper.HotelMapper;
import com.example.test.mapper.HotelTranslationMapper;
import com.example.test.repository.HotelRepository;
import com.example.test.repository.HotelTranslationRepository;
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
    private final HotelTranslationMapper hotelTranslationMapper;
    private final HotelTranslationRepository hotelTranslationRepository;

    @Override
    public Mono<HotelDto> importHotelByIdAndLang(Long id, String lang) {
        return cupidApiClient.fetchHotelById(id, lang)
        .flatMap(response -> {
            if (response == null) {
                return Mono.empty();
            }

            return Mono.fromCallable(() -> {
                if ("en".equalsIgnoreCase(lang)) {
                    Hotel newHotelData = hotelMapper.toEntity(response, lang);

                    Hotel hotel = hotelRepository
                            .findByHotelIdAndCupidId(newHotelData.getHotelId(), newHotelData.getCupidId())
                            .map(existing -> {
                                hotelMapper.updateHotelFromEntity(newHotelData, existing);
                                return existing;
                            })
                            .orElse(newHotelData);

                    Hotel saved = hotelRepository.save(hotel);
                    return hotelMapper.toDto(saved);

                } else {
                    Hotel hotel = hotelRepository.findByHotelIdAndCupidId(id, response.getCupidId())
                            .orElseThrow(() -> new IllegalStateException("Hotel not found in DB. Import English first."));

                    HotelTranslation translation = hotelTranslationRepository
                            .findByHotel_HotelIdAndLanguage(hotel.getHotelId(), lang)
                            .map(existing -> {
                                hotelTranslationMapper.updateTranslationFromResponse(response, existing, lang);
                                return existing;
                            })
                            .orElseGet(() -> {
                                HotelTranslation newTranslation = hotelTranslationMapper.toEntity(response, lang);
                                newTranslation.setHotel(hotel);
                                return newTranslation;
                            });

                    translation.setLanguage(lang);
                    hotelTranslationRepository.save(translation);
                    return hotelMapper.toDto(hotel); // still return HotelDto (default + translations if you want)
                }
            }).subscribeOn(Schedulers.boundedElastic());
        });
    }

}
