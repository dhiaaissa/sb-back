package com.inspark.sabeel.partners.domain.port.input;

import com.inspark.sabeel.partners.domain.model.Opportunity;
import com.inspark.sabeel.partners.domain.model.Training;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Interface defining the use cases for Training. */
public interface TrainingUseCases {

    /**
     * Creates a new Training.
     *
     * @param training the Training to create
     * @return the created Training
     */
    Training create(Training training, UUID partnerId);

    /**
     * Updates an existing Training.
     *
     * @param training the Training to update
     * @return the updated Training
     */
    Training update(Training training);

    /**
     * Finds a Training by its ID.
     *
     * @param id the ID of the Training to find
     * @return the found Training
     */
    Training findById(UUID id);

    /**
     * Finds all Trainings.
     *
     * @return a list of all Trainings
     */
    List<Training> findAll();

    /**
     * Finds all Trainings with pagination and optional search.
     *
     * @param search the search term to filter Trainings
     * @param pageable the pagination information
     * @return a paginated list of Trainings
     */
    Page<Training> findAllPaginated(String search, Pageable pageable, UUID partnerId);

    /**
     * Deletes a Training by its ID.
     *
     * @param id the ID of the Training to delete
     */
    void deleteById(UUID id);

	List<Training> findFavoriteTrainings();
}
