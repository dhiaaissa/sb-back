package com.inspark.sabeel.matching.domain.port.input;

import com.inspark.sabeel.matching.domain.model.MatchedTraining;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TrainingMatchingUseCases {
    Page<MatchedTraining> matchTrainings(
            UUID userId,
            Pageable pageable,
            Double currentLatitude,
            Double currentLongitude,
            Boolean matchWithCurrentLocation,
            int searchDistanceInKm);
}
