package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import java.util.Set;
import java.util.UUID;

/** Interface defining the use cases for managing WorkExperience entities. */
public interface WorkExperienceUseCases {

    /**
     * Saves a new WorkExperience entity.
     *
     * @param workExperience the WorkExperience entity to save
     * @return the saved WorkExperience entity
     */
    WorkExperience save(WorkExperience workExperience, Set<Skill> skills, UUID userId);

    /**
     * Modifies an existing WorkExperience entity for a specific user.
     *
     * @param workExperience the WorkExperience entity with updated information
     * @param userId the UUID of the user whose WorkExperience entity is to be modified
     * @return the modified WorkExperience entity
     */
    WorkExperience modify(WorkExperience workExperience, UUID userId);

    /**
     * Retrieves a WorkExperience entity by the user's UUID.
     *
     * @param userId the UUID of the user
     * @return the WorkExperience entity associated with the given userId
     */
    WorkExperience getByUserId(UUID userId);

    /**
     * Retrieves a WorkExperience entity by its UUID.
     *
     * @param id the UUID of the WorkExperience entity
     * @return the WorkExperience entity with the given id
     */
    WorkExperience getById(UUID id);

    /**
     * Deletes a WorkExperience entity by its UUID.
     *
     * @param id the UUID of the WorkExperience entity to delete
     */
    void deleteById(UUID id);
}
