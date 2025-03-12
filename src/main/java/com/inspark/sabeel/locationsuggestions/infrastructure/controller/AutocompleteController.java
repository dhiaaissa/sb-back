package com.inspark.sabeel.locationsuggestions.infrastructure.controller;

import com.google.maps.model.AutocompletePrediction;
import com.inspark.sabeel.locationsuggestions.domain.model.DetailsResponse;
import com.inspark.sabeel.locationsuggestions.domain.service.AutoCompleteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/places")
@Tag(name = "Autocomplete API", description = "API for place autocomplete and details")
public class AutocompleteController {

    private final AutoCompleteService autoCompleteService;

    @GetMapping("/autocomplete")
    @Operation(
            summary = "Get place autocomplete suggestions",
            description = "Returns a list of place predictions based on the input string")
    public AutocompletePrediction[] getAutocomplete(
            @Parameter(description = "Input string for autocomplete", required = true) @RequestParam String input) {
        return autoCompleteService.autoComplete(input);
    }

    @GetMapping("/details")
    @Operation(
            summary = "Get place details",
            description = "Returns detailed information about a place based on the place ID")
    public DetailsResponse getPlaceDetails(
            @Parameter(description = "Place ID for fetching details", required = true) @RequestParam String placeId) {
        return autoCompleteService.getPlaceDetails(placeId);
    }
}
