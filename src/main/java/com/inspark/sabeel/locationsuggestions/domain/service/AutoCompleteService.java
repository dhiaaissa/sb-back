package com.inspark.sabeel.locationsuggestions.domain.service;

import com.google.maps.GeoApiContext;
import com.google.maps.PlaceAutocompleteRequest;
import com.google.maps.PlacesApi;
import com.google.maps.errors.ApiException;
import com.google.maps.model.*;
import com.inspark.sabeel.exception.AutoCompleteException;
import com.inspark.sabeel.locationsuggestions.domain.model.DetailsResponse;
import com.inspark.sabeel.shared.entity.Location;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AutoCompleteService {

    private final GeoApiContext geoApiContext;

    public AutoCompleteService(@Value("${google.places.api.key}") String googleApiKey) {
        this.geoApiContext = new GeoApiContext.Builder().apiKey(googleApiKey).build();
    }

    public AutocompletePrediction[] autoComplete(String input) {
        try {
            PlaceAutocompleteRequest.SessionToken sessionToken = new PlaceAutocompleteRequest.SessionToken();
            ComponentFilter componentFilter = new ComponentFilter("country", "TN");
            return PlacesApi.placeAutocomplete(geoApiContext, input, sessionToken)
                    .sessionToken(sessionToken)
                    .components(componentFilter)
                    .language("ar")
                    .await();

        } catch (ApiException | InterruptedException | IOException e) {
            throw new AutoCompleteException(AutoCompleteException.AutoCompleteExceptionType.AUTO_COMPLETE_ERROR);
        }
    }

    public DetailsResponse getPlaceDetails(String placeId) {
        PlaceAutocompleteRequest.SessionToken sessionToken = new PlaceAutocompleteRequest.SessionToken();

        try {
            PlaceDetails details = PlacesApi.placeDetails(geoApiContext, placeId)
                    .sessionToken(sessionToken)
                    .language("ar")
                    .await();

            if (details == null) {
                throw new AutoCompleteException(AutoCompleteException.AutoCompleteExceptionType.AUTO_COMPLETE_ERROR);
            }

            LatLng location = details.geometry.location;

            String country = extractAddressComponent(details.addressComponents, AddressComponentType.COUNTRY);
            String city = extractAddressComponent(details.addressComponents, AddressComponentType.LOCALITY);
            String state = extractAddressComponent(
                    details.addressComponents, AddressComponentType.ADMINISTRATIVE_AREA_LEVEL_1);

            return new DetailsResponse(
                    Location.builder()
                            .address(details.formattedAddress)
                            .latitude(location.lat)
                            .longitude(location.lng)
                            .country(country)
                            .city(city)
                            .state(state)
                            .build(),
                    details);

        } catch (ApiException | InterruptedException | IOException e) {
            throw new AutoCompleteException(AutoCompleteException.AutoCompleteExceptionType.AUTO_COMPLETE_ERROR);
        }
    }

    private String extractAddressComponent(AddressComponent[] addressComponents, AddressComponentType typeToExtract) {
        for (AddressComponent component : addressComponents) {
            for (AddressComponentType type : component.types) {
                if (type == typeToExtract) {
                    return component.longName;
                }
            }
        }
        return "";
    }
}
