package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.Education;

import java.util.UUID;

public interface EducationUseCases {
    Education save(Education education);

    Education modify(Education education, UUID userId);

    Education getByUserId(UUID userId);

    Education getById(UUID id);

    void delete(UUID id);
}
