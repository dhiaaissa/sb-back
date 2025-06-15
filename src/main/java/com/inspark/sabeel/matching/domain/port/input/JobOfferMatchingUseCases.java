package com.inspark.sabeel.matching.domain.port.input;

import com.inspark.sabeel.matching.domain.model.MatchedJobOffer;

import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface JobOfferMatchingUseCases {
    Page<MatchedJobOffer> matchJobOffers(
            UUID userId,
            Pageable pageable,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int searchDistanceInKm);





}
