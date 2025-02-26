package com.inspark.sabeel.profilling.infrastructure.adapter.persistance;

import com.inspark.sabeel.profilling.domain.model.Training;
import com.inspark.sabeel.profilling.domain.port.output.Trainings;
import com.inspark.sabeel.profilling.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import com.inspark.sabeel.profilling.infrastructure.repository.TrainingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TrainingJpaAdapter implements Trainings {

    private final TrainingRepository trainingRepository;
    private final UserProfileMapper userProfileMapper;

    @Override
    public Training save(Training training) {
        TrainingEntity trainingEntity = userProfileMapper.toTrainingEntity(training);
        return userProfileMapper.toTraining(trainingRepository.save(trainingEntity));
    }

    @Override
    public Training modify(Training training, UUID userId) {
        TrainingEntity oldTraining = trainingRepository.findByUserId(userId).orElseThrow(null);
        oldTraining.setTrainingName(training.getTrainingName());
        oldTraining.setHasTraining(training.getHasTraining());
        oldTraining.setHasDesiredTraining(training.getHasDesiredTraining());
        oldTraining.setDesiredTrainingName(training.getDesiredTrainingName());
        return userProfileMapper.toTraining(trainingRepository.save(oldTraining));
    }

    @Override
    public Training getByUserId(UUID userId) {
        return trainingRepository.findByUserId(userId).map(userProfileMapper::toTraining).orElseThrow(null);
    }

    @Override
    public Optional<Training> getById(UUID id) {
        return trainingRepository.findById(id).map(userProfileMapper::toTraining);
    }

    @Override
    public void delete(UUID id) {
        trainingRepository.deleteById(id);
    }
}
