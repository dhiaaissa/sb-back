package com.inspark.sabeel.profilling.domain.port.output;

import com.inspark.sabeel.profilling.domain.model.Education;

import java.util.Optional;
import java.util.UUID;

public interface Educations {
    Education save(Education education);

    Education modify(Education education, UUID userId);

    Education getByUserId(UUID userId);

    Optional<Education> getById(UUID id);

    void deleteById(UUID id);
}
