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

import java.util.stream.Collectors;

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
            Hotel newHotelData = hotelMapper.toEntity(response, lang);

            Hotel hotel = hotelRepository
                    .findByHotelIdAndCupidId(newHotelData.getHotelId(), newHotelData.getCupidId())
                    .map(existing -> {
                        hotelMapper.updateHotelFromEntity(newHotelData, existing);
                        normalizeRelations(existing);
                        attachManagedFacilities(existing);
                        return existing;
                    })
                    .orElseGet(() -> {
                        normalizeRelations(newHotelData);
                        attachManagedFacilities(newHotelData);
                        return newHotelData;
                    });

            return hotelMapper.toDto(hotelRepository.save(hotel));
        } else {
            Hotel hotel = hotelRepository.findByHotelIdAndCupidId(id, response.getCupidId())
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
    @Transactional
    public HotelDto getHotelFromDb(Long id, String lang) {
        return hotelRepository.findHotelWithAllData(id)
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

    private void normalizeRelations(Hotel hotel) {
        if (hotel.getCheckin() != null) {
            var checkin = hotel.getCheckin();
            checkin.setHotel(hotel);

            if (checkin.getInstructions() != null) {
                checkin.getInstructions().forEach(instr -> instr.setCheckin(checkin));
            }
        }

        if (hotel.getPhotos() != null) {
            hotel.getPhotos().forEach(photo -> photo.setHotel(hotel));
        }

        if (hotel.getPolicies() != null) {
            hotel.getPolicies().forEach(policy -> policy.setHotel(hotel));
        }

        if (hotel.getRooms() != null) {
            hotel.getRooms().forEach(room -> room.setHotel(hotel));
        }

        if (hotel.getTranslations() != null) {
            hotel.getTranslations().forEach(tr -> tr.setHotel(hotel));
        }
    }

    private void attachManagedFacilities(Hotel hotel) {
        if (hotel.getFacilities() != null && !hotel.getFacilities().isEmpty()) {
            var managedFacilities = hotel.getFacilities().stream()
                    .map(f -> facilityService.findOrCreate(
                            f.getFacilityId(),
                            f.getFacility(),
                            f.getSort()
                    ))
                    .collect(Collectors.toSet());
            hotel.setFacilities(managedFacilities);
        }
    }
}
