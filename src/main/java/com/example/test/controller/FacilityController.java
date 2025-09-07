package com.example.test.controller;

import com.example.test.dto.facility.FacilityDto;
import com.example.test.service.FacilityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facilities")
@RequiredArgsConstructor
@Tag(name = "Facilities", description = "Cupid Facilities API")
public class FacilityController {

    private final FacilityService facilityService;

    @Operation(
            summary = "Sync all facilities from Cupid",
            description = "Fetch facilities from Cupid API and upsert them into the database (with translations)."
    )
    @ApiResponse(responseCode = "200", description = "Facilities synced successfully")
    @PostMapping("/sync")
    public ResponseEntity<Void> syncFacilities() {
        facilityService.syncFacilitiesFromCupid();
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Get all facilities",
            description = "Retrieve facilities in the selected language (default = English). " +
                    "If translations exist for the language, they will be returned instead of English."
    )
    @ApiResponse(
            responseCode = "200",
            description = "List of facilities",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = FacilityDto.class)))
    )
    @GetMapping
    public ResponseEntity<List<FacilityDto>> getFacilities(
            @Parameter(description = "Language code (default = en)", example = "fr")
            @RequestParam(defaultValue = "en") String lang
    ) {
        return ResponseEntity.ok(facilityService.getFacilities(lang));
    }
}
