package com.inspark.sabeel.partners.domain.port.input;

import com.inspark.sabeel.partners.domain.model.JobOffer;
import java.util.List;
import java.util.UUID;

import com.inspark.sabeel.partners.domain.model.Opportunity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Interface defining the use cases for JobOffer. */
public interface JobOfferUseCases {

    /**
     * Creates a new JobOffer.
     *
     * @param jobOffer the JobOffer to create
     * @return the created JobOffer
     */
    JobOffer create(JobOffer jobOffer, UUID partnerId);

    /**
     * Updates an existing JobOffer.
     *
     * @param jobOffer the JobOffer to update
     * @return the updated JobOffer
     */
    JobOffer update(JobOffer jobOffer);

    /**
     * Finds a JobOffer by its ID.
     *
     * @param id the ID of the JobOffer to find
     * @return the found JobOffer
     */
    JobOffer findById(UUID id);

    /**
     * Finds all JobOffers.
     *
     * @return a list of all JobOffers
     */
    List<JobOffer> findAll();

    /**
     * Finds all JobOffers with pagination and optional search.
     *
     * @param search the search term to filter JobOffers
     * @param pageable the pagination information
     * @return a paginated list of JobOffers
     */
    Page<JobOffer> findAllPaginated(String search, Pageable pageable, UUID partnerId);

    /**
     * Deletes a JobOffer by its ID.
     *
     * @param id the ID of the JobOffer to delete
     */
    void deleteById(UUID id);


	List<JobOffer> findFavoriteJobOffers();
}
