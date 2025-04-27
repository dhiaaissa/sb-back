package com.inspark.sabeel.partners.domain.port.output;

import com.inspark.sabeel.partners.domain.model.JobOffer;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface JobOffers {
    JobOffer create(JobOffer jobOffer);

    JobOffer update(JobOffer jobOffer);

    Optional<JobOffer> findById(UUID id);

    List<JobOffer> findAll();

    Page<JobOffer> findNearbyJobOffers(double latitude, double longitude, double distance, Pageable pageable);

    Page<JobOffer> findAllPaginated(String search, Pageable pageable, UUID partnerId);

    void deleteById(UUID id);

	List<JobOffer> findFavoriteJobOffers();
}
