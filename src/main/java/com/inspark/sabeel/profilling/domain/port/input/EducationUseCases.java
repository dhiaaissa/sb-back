package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.Education;

import java.util.UUID;

/**
 * Interface defining the use cases for managing Education entities.
 */
public interface EducationUseCases {

    /**
     * Saves a new Education entity.
     *
     * @param education the Education entity to save
     * @return the saved Education entity
     */
    Education save(Education education);

    /**
     * Modifies an existing Education entity for a specific user.
     *
     * @param education the Education entity with updated information
     * @param userId the UUID of the user whose Education entity is to be modified
     * @return the modified Education entity
     */
    Education modify(Education education, UUID userId);

    /**
     * Retrieves an Education entity by the user's UUID.
     *
     * @param userId the UUID of the user
     * @return the Education entity associated with the given userId
     */
    Education getByUserId(UUID userId);

    /**
     * Retrieves an Education entity by its UUID.
     *
     * @param id the UUID of the Education entity
     * @return the Education entity with the given id
     */
    Education getById(UUID id);

    /**
     * Deletes an Education entity by its UUID.
     *
     * @param id the UUID of the Education entity to delete
     */
    void deleteById(UUID id);
}