package com.example.test.service.impl;

import com.example.test.client.CupidApiClient;
import com.example.test.dto.cupid.CupidHotelResponse;
import com.example.test.dto.hotel.HotelDto;
import com.example.test.entity.Hotel;
import com.example.test.entity.HotelTranslation;
import com.example.test.mapper.HotelMapper;
import com.example.test.mapper.HotelTranslationMapper;
import com.example.test.repository.HotelRepository;
import com.example.test.repository.HotelTranslationRepository;
import com.example.test.service.FacilityService;
import com.example.test.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final CupidApiClient cupidApiClient;
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;
    private final HotelTranslationMapper hotelTranslationMapper;
    private final HotelTranslationRepository hotelTranslationRepository;
    private final FacilityService facilityService;

    @Override
    @Transactional
    public HotelDto importHotelByIdAndLang(Long id, String lang) {
        CupidHotelResponse response = cupidApiClient.fetchHotelById(id, lang);

        if (response == null) {
            return null;
        }

        if ("en".equalsIgnoreCase(lang)) {
            Hotel newHotelData = hotelMapper.toEntity(response, lang, facilityService, this);

            Hotel hotel = hotelRepository
                    .findByHotelId(newHotelData.getHotelId())
                    .map(existing -> {
                        hotelMapper.updateHotelFromEntity(newHotelData, existing);
                        return existing;
                    })
                    .orElse(newHotelData);

            return hotelMapper.toDto(hotelRepository.save(hotel));

        } else {
            Hotel hotel = hotelRepository.findByHotelId(id)
                    .orElseThrow(() -> new IllegalStateException("Hotel not found. Import English first."));

            HotelTranslation translation = hotelTranslationRepository
                    .findByHotel_HotelIdAndLanguage(hotel.getHotelId(), lang)
                    .map(existing -> {
                        hotelTranslationMapper.updateTranslationFromResponse(response, existing, lang);
                        return existing;
                    })
                    .orElseGet(() -> {
                        HotelTranslation newTranslation = hotelTranslationMapper.toEntity(response, lang);
                        newTranslation.setHotel(hotel);
                        newTranslation.setLanguage(lang);
                        return newTranslation;
                    });

            hotelTranslationRepository.save(translation);

            return hotelTranslationMapper.toDto(translation);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public HotelDto getHotelFromDb(Long id, String lang) {
        return hotelRepository.findByHotelId(id)
                .map(hotel -> {
                    HotelDto dto = hotelMapper.toDto(hotel);

                    if (!"en".equalsIgnoreCase(lang)) {
                        hotel.getTranslations().stream()
                                .filter(t -> t.getLanguage().equalsIgnoreCase(lang))
                                .findFirst()
                                .ifPresent(translation -> hotelMapper.applyTranslation(dto, translation));
                    }

                    return dto;
                })
                .orElse(null);
    }
}