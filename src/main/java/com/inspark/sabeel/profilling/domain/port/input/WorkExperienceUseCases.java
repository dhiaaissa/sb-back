package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.WorkExperience;

import java.util.UUID;

public interface WorkExperienceUseCases {
    WorkExperience save(WorkExperience workExperience);

    WorkExperience modify(WorkExperience workExperience, UUID userId);

    WorkExperience getByUserId(UUID userId);

    WorkExperience getById(UUID id);

    void delete(UUID id);
}
