package com.inspark.sabeel.profilling.domain.port.output;

import com.inspark.sabeel.profilling.domain.model.Training;

import java.util.Optional;
import java.util.UUID;

public interface Trainings {
    Training save(Training training);

    Training modify(Training training, UUID userId);

    Training getByUserId(UUID userId);

    Optional<Training> getById(UUID id);

    void deleteById(UUID id);
}
