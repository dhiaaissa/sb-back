package com.inspark.sabeel.matching.infrastructure.controller;

import com.inspark.sabeel.matching.domain.model.MatchedJobOffer;
import com.inspark.sabeel.matching.domain.model.MatchedTraining;
import com.inspark.sabeel.matching.domain.service.JobOfferMatchingService;
import com.inspark.sabeel.matching.domain.service.TrainingMatchingService;
import com.inspark.sabeel.matching.infrastructure.dto.MatchedJobOfferDto;
import com.inspark.sabeel.matching.infrastructure.dto.MatchedTrainingDto;
import com.inspark.sabeel.matching.infrastructure.mapper.MatchingMapper;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import com.inspark.sabeel.utils.AuthUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/matching")
@Tag(name = "Matching", description = "Matching API")
@RequiredArgsConstructor
public class MatchingController {

    private final JobOfferMatchingService jobOfferMatchingService;
    private final TrainingMatchingService trainingMatchingService;
    private final MatchingMapper matchingMapper;

    @GetMapping("/job-offers")
    public ResponseEntity<CustomPage<MatchedJobOfferDto>> matchJobOffers(
            @RequestParam(defaultValue = "5") int limit,
            @RequestParam(required = false) Double currentLatitude,
            @RequestParam(required = false) Double currentLongitude,
            @RequestParam(defaultValue = "false") Boolean matchWithCurrentLocation,
            @RequestParam(defaultValue = "5") int distanceInKm) {

        if (matchWithCurrentLocation && (currentLatitude == null || currentLongitude == null)) {
            throw new IllegalArgumentException(
                    "currentLatitude and currentLongitude are required when matchWithCurrentLocation is true");
        }

        UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
        Page<MatchedJobOffer> matchedJobOffers = this.jobOfferMatchingService.matchJobOffers(
                userId, limit, currentLatitude, currentLongitude, matchWithCurrentLocation, distanceInKm);
        Page<MatchedJobOfferDto> dtoList = matchedJobOffers.map(matchingMapper::toDto);

        return ResponseEntity.ok(PageMapper.toCustomPage(dtoList));
    }

    @GetMapping("/trainings")
    public ResponseEntity<CustomPage<MatchedTrainingDto>> matchTrainings(
            @RequestParam(defaultValue = "5") int limit,
            @RequestParam(required = false) Double currentLatitude,
            @RequestParam(required = false) Double currentLongitude,
            @RequestParam(defaultValue = "false") Boolean matchWithCurrentLocation,
            @RequestParam(defaultValue = "5") int distanceInKm) {

        if (matchWithCurrentLocation && (currentLatitude == null || currentLongitude == null)) {
            throw new IllegalArgumentException(
                    "currentLatitude and currentLongitude are required when matchWithCurrentLocation is true");
        }

        UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
        Page<MatchedTraining> matchedJobOffers = this.trainingMatchingService.matchTrainings(
                userId, limit, currentLatitude, currentLongitude, matchWithCurrentLocation, distanceInKm);
        Page<MatchedTrainingDto> dtoList = matchedJobOffers.map(matchingMapper::toDto);

        return ResponseEntity.ok(PageMapper.toCustomPage(dtoList));
    }
}
