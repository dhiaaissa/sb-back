package com.inspark.sabeel.partners.domain.port.input;

import com.inspark.sabeel.partners.domain.model.Skill;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Interface defining the use cases for Skill. */
public interface SkillUseCase {

    /**
     * Creates a new Skill.
     *
     * @param skill the Skill to create
     * @return the created Skill
     */
    Skill create(Skill skill);

    /**
     * Creates multiple Skills in a batch.
     *
     * @param skills the list of Skills to create
     * @return the list of created Skills
     */
    List<Skill> batchCreate(List<Skill> skills);

    /**
     * Updates an existing Skill.
     *
     * @param skill the Skill to update
     * @return the updated Skill
     */
    Skill update(Skill skill);

    /**
     * Finds a Skill by its ID.
     *
     * @param id the ID of the Skill to find
     * @return the found Skill
     */
    Skill findById(UUID id);

    /**
     * Finds all Skills.
     *
     * @return a list of all Skills
     */
    List<Skill> findAll();

    /**
     * Finds all Skills with pagination and optional search criteria.
     *
     * @param criteria the search criteria to filter Skills
     * @param pageable the pagination information
     * @return a paginated list of Skills
     */
    Page<Skill> findAllPaginated(String criteria, Pageable pageable);

    /**
     * Deletes a Skill by its ID.
     *
     * @param id the ID of the Skill to delete
     */
    void deleteById(UUID id);

    /** Deletes all Skills. */
    void deleteAll();
}
