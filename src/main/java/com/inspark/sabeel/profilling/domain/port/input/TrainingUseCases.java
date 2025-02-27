package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.Training;

import java.util.UUID;

/**
 * Interface defining the use cases for managing Training entities.
 */
public interface TrainingUseCases {

    /**
     * Saves a new Training entity.
     *
     * @param training the Training entity to save
     * @return the saved Training entity
     */
    Training save(Training training);

    /**
     * Modifies an existing Training entity for a specific user.
     *
     * @param training the Training entity with updated information
     * @param userId the UUID of the user whose Training entity is to be modified
     * @return the modified Training entity
     */
    Training modify(Training training, UUID userId);

    /**
     * Retrieves a Training entity by the user's UUID.
     *
     * @param userId the UUID of the user
     * @return the Training entity associated with the given userId
     */
    Training getByUserId(UUID userId);

    /**
     * Retrieves a Training entity by its UUID.
     *
     * @param id the UUID of the Training entity
     * @return the Training entity with the given id
     */
    Training getById(UUID id);

    /**
     * Deletes a Training entity by its UUID.
     *
     * @param id the UUID of the Training entity to delete
     */
    void deleteById(UUID id);
}
