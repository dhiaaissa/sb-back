package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.UserConstraint;

import java.util.UUID;

/**
 * Interface defining the use cases for managing UserConstraint entities.
 */
public interface UserConstraintUseCases {

    /**
     * Saves a new UserConstraint entity.
     *
     * @param userConstraints the UserConstraint entity to save
     * @return the saved UserConstraint entity
     */
    UserConstraint save(UserConstraint userConstraints);

    /**
     * Modifies an existing UserConstraint entity for a specific user.
     *
     * @param userConstraints the UserConstraint entity with updated information
     * @param userId the UUID of the user whose UserConstraint entity is to be modified
     * @return the modified UserConstraint entity
     */
    UserConstraint modify(UserConstraint userConstraints, UUID userId);

    /**
     * Retrieves a UserConstraint entity by the user's UUID.
     *
     * @param userId the UUID of the user
     * @return the UserConstraint entity associated with the given userId
     */
    UserConstraint getByUserId(UUID userId);

    /**
     * Retrieves a UserConstraint entity by its UUID.
     *
     * @param id the UUID of the UserConstraint entity
     * @return the UserConstraint entity with the given id
     */
    UserConstraint getById(UUID id);

    /**
     * Deletes a UserConstraint entity by its UUID.
     *
     * @param id the UUID of the UserConstraint entity to delete
     */
    void deleteById(UUID id);
}
