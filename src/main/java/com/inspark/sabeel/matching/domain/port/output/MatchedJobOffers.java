package com.inspark.sabeel.matching.domain.port.output;

import com.inspark.sabeel.matching.domain.model.MatchedJobOffer;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MatchedJobOffers {
    MatchedJobOffer create(MatchedJobOffer jobOffer);

    List<MatchedJobOffer> createBatch(List<MatchedJobOffer> jobOffers);

    Optional<MatchedJobOffer> findById(UUID id);

    void deleteById(UUID id);

    List<MatchedJobOffer> findAll();

    List<MatchedJobOffer> findByUserId(UUID userId);

    void deleteAllByIdInBatch(List<UUID> matchesToDelete);
}
