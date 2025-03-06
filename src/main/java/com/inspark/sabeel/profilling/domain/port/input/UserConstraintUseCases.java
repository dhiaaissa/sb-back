package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.UserConstraint;
import java.util.UUID;

/** Interface defining the use cases for managing UserConstraint entities. */
public interface UserConstraintUseCases {

    /**
     * Saves a new UserConstraint entity.
     *
     * @param userConstraints the UserConstraint entity to save
     * @return the saved UserConstraint entity
     */
    UserConstraint save(UserConstraint userConstraints);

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
