package com.inspark.sabeel.profilling.domain.port.output;

import com.inspark.sabeel.profilling.domain.model.WorkExperience;

import java.util.Optional;
import java.util.UUID;

public interface WorkExperiences {
    WorkExperience save(WorkExperience workExperience);

    WorkExperience modify(WorkExperience workExperience, UUID userId);

    WorkExperience getByUserId(UUID userId);

    Optional<WorkExperience> getById(UUID id);

    void deleteById(UUID id);
}
