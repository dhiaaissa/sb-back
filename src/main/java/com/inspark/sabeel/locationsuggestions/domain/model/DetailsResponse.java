package com.inspark.sabeel.locationsuggestions.domain.model;

import com.google.maps.model.PlaceDetails;
import com.inspark.sabeel.shared.entity.Location;

public record DetailsResponse(Location location, PlaceDetails placeDetails) {}
