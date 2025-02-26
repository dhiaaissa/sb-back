package com.inspark.sabeel.profilling.domain.port.input;

import com.inspark.sabeel.profilling.domain.model.Training;

import java.util.Optional;
import java.util.UUID;

public interface TrainingUseCases {
    Training save(Training training);

    Training modify(Training training, UUID userId);

    Training getByUserId(UUID userId);

    Training getById(UUID id);

    void delete(UUID id);
}
