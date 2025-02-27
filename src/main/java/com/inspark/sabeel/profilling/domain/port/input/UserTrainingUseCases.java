package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.UserTraining;
import java.util.UUID;

/** Interface defining the use cases for managing Training entities. */
public interface UserTrainingUseCases {

  /**
   * Saves a new Training entity.
   *
   * @param userTraining the Training entity to save
   * @return the saved Training entity
   */
  UserTraining save(UserTraining userTraining);

  /**
   * Modifies an existing Training entity for a specific user.
   *
   * @param userTraining the Training entity with updated information
   * @param userId the UUID of the user whose Training entity is to be modified
   * @return the modified Training entity
   */
  UserTraining modify(UserTraining userTraining, UUID userId);

  /**
   * Retrieves a Training entity by the user's UUID.
   *
   * @param userId the UUID of the user
   * @return the Training entity associated with the given userId
   */
  UserTraining getByUserId(UUID userId);

  /**
   * Retrieves a Training entity by its UUID.
   *
   * @param id the UUID of the Training entity
   * @return the Training entity with the given id
   */
  UserTraining getById(UUID id);

  /**
   * Deletes a Training entity by its UUID.
   *
   * @param id the UUID of the Training entity to delete
   */
  void deleteById(UUID id);
}
