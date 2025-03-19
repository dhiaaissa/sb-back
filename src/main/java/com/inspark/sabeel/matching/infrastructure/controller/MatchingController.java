package com.inspark.sabeel.matching.infrastructure.controller;

import com.inspark.sabeel.matching.domain.model.MatchedJobOffer;
import com.inspark.sabeel.matching.domain.model.MatchedTraining;
import com.inspark.sabeel.matching.domain.port.input.JobOfferMatchingUseCases;
import com.inspark.sabeel.matching.domain.port.input.TrainingMatchingUseCases;
import com.inspark.sabeel.matching.infrastructure.dto.MatchedJobOfferDto;
import com.inspark.sabeel.matching.infrastructure.dto.MatchedTrainingDto;
import com.inspark.sabeel.matching.infrastructure.mapper.MatchingMapper;
import com.inspark.sabeel.shared.pagination.CustomPage;
import com.inspark.sabeel.shared.pagination.PageMapper;
import com.inspark.sabeel.shared.pagination.PaginationUtils;
import com.inspark.sabeel.utils.AuthUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/matching")
@Tag(name = "Matching", description = "Endpoints for matching users with job offers and trainings")
@RequiredArgsConstructor
public class MatchingController {

    private final JobOfferMatchingUseCases jobOfferMatchingUseCases;
    private final TrainingMatchingUseCases trainingMatchingUseCases;
    private final MatchingMapper matchingMapper;

    @GetMapping("/job-offers")
    @Operation(
            summary = "Match job offers",
            description = "Find job offers that match the user's profile and preferences.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful match",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CustomPage.class))),
                @ApiResponse(responseCode = "400", description = "Invalid request parameters", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<CustomPage<MatchedJobOfferDto>> matchJobOffers(
            @Parameter(description = "Current latitude of the user", example = "37.7749")
                    @RequestParam(required = false)
                    Double currentLatitude,
            @Parameter(description = "Current longitude of the user", example = "-122.4194")
                    @RequestParam(required = false)
                    Double currentLongitude,
            @Parameter(description = "Whether to match with the current location", example = "false")
                    @RequestParam(defaultValue = "false")
                    Boolean matchWithCurrentLocation,
            @Parameter(description = "Distance in kilometers to search for job offers", example = "5")
                    @RequestParam(defaultValue = "5")
                    int distanceInKm,
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10") int limit,
            @Parameter(description = "Page number (starting from 0)", example = "0") @RequestParam(defaultValue = "0")
                    int page,
            @Parameter(description = "Sort field", example = "id") @RequestParam(defaultValue = "id", required = false)
                    String sort,
            @Parameter(description = "Sort direction (ASC or DESC)", example = "ASC")
                    @RequestParam(defaultValue = "ASC")
                    String sortDirection) {

        if (matchWithCurrentLocation && (currentLatitude == null || currentLongitude == null)) {
            throw new IllegalArgumentException(
                    "currentLatitude and currentLongitude are required when matchWithCurrentLocation is true");
        }

        Pageable pageable = PaginationUtils.createPageable(page, limit, sort, sortDirection);

        UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
        Page<MatchedJobOffer> matchedJobOffers = this.jobOfferMatchingUseCases.matchJobOffers(
                userId, pageable, currentLatitude, currentLongitude, matchWithCurrentLocation, distanceInKm);
        Page<MatchedJobOfferDto> dtoList = matchedJobOffers.map(matchingMapper::toDto);

        return ResponseEntity.ok(PageMapper.toCustomPage(dtoList));
    }

    @GetMapping("/trainings")
    @Operation(
            summary = "Match trainings",
            description = "Find trainings that match the user's profile and preferences.")
    @ApiResponses(
            value = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successful match",
                        content =
                                @Content(
                                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = CustomPage.class))),
                @ApiResponse(responseCode = "400", description = "Invalid request parameters", content = @Content),
                @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
            })
    public ResponseEntity<CustomPage<MatchedTrainingDto>> matchTrainings(
            @Parameter(description = "Current latitude of the user", example = "37.7749")
                    @RequestParam(required = false)
                    Double currentLatitude,
            @Parameter(description = "Current longitude of the user", example = "-122.4194")
                    @RequestParam(required = false)
                    Double currentLongitude,
            @Parameter(description = "Whether to match with the current location", example = "false")
                    @RequestParam(defaultValue = "false")
                    Boolean matchWithCurrentLocation,
            @Parameter(description = "Distance in kilometers to search for trainings", example = "5")
                    @RequestParam(defaultValue = "5")
                    int distanceInKm,
            @Parameter(description = "Page size", example = "10") @RequestParam(defaultValue = "10") int limit,
            @Parameter(description = "Page number (starting from 0)", example = "0") @RequestParam(defaultValue = "0")
                    int page,
            @Parameter(description = "Sort field", example = "id") @RequestParam(defaultValue = "id", required = false)
                    String sort,
            @Parameter(description = "Sort direction (ASC or DESC)", example = "ASC")
                    @RequestParam(defaultValue = "ASC")
                    String sortDirection) {

        if (matchWithCurrentLocation && (currentLatitude == null || currentLongitude == null)) {
            throw new IllegalArgumentException(
                    "currentLatitude and currentLongitude are required when matchWithCurrentLocation is true");
        }

        UUID userId = AuthUtils.getCurrentAuthenticatedUserId();
        Pageable pageable = PaginationUtils.createPageable(page, limit, sort, sortDirection);

        Page<MatchedTraining> matchedTrainings = this.trainingMatchingUseCases.matchTrainings(
                userId, pageable, currentLatitude, currentLongitude, matchWithCurrentLocation, distanceInKm);
        Page<MatchedTrainingDto> dtoList = matchedTrainings.map(matchingMapper::toDto);

        return ResponseEntity.ok(PageMapper.toCustomPage(dtoList));
    }
}
