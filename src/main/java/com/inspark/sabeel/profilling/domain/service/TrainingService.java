package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.port.input.TrainingUseCases;
import com.inspark.sabeel.profilling.domain.port.output.Trainings;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TrainingService implements TrainingUseCases {

    private final Trainings trainings;

    @Override
    public Training save(Training training) {
        return trainings.save(training);
    }

    @Override
    public Training modify(Training training, UUID userId) {
        return trainings.modify(training, userId);
    }

    @Override
    public Training getByUserId(UUID userId) {
        return trainings.getByUserId(userId);
    }

    @Override
    public Training getById(UUID id) {
        return trainings.getById(id).orElseThrow(
                () ->
                        new NotFoundException(
                                NotFoundException.NotFoundExceptionType.TRAINING_NOT_FOUND)
        );
    }

    @Override
    public void deleteById(UUID id) {
        this.getById(id);
        trainings.deleteById(id);
    }
}
