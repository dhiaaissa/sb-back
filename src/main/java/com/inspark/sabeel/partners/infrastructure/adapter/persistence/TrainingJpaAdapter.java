package com.inspark.sabeel.partners.infrastructure.adapter.persistence;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.model.Training;
import com.inspark.sabeel.partners.domain.port.output.Trainings;
import com.inspark.sabeel.partners.infrastructure.adapter.specification.TrainingSpecification;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.partners.infrastructure.mapper.TrainingMapper;
import com.inspark.sabeel.partners.infrastructure.repository.TrainingRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class TrainingJpaAdapter implements Trainings {
    private final TrainingRepository trainingRepository;
    private final TrainingMapper trainingMapper;

    @Override
    public Training create(Training training) {
        TrainingEntity trainingEntity = trainingMapper.toEntity(training);
        TrainingEntity savedEntity = trainingRepository.save(trainingEntity);
        return trainingMapper.toModel(savedEntity);
    }

    @Override
    public Training update(Training training) {
        TrainingEntity oldTrainingEntity = trainingRepository
                .findById(training.getId())
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.TRAINING_NOT_FOUND));
        TrainingEntity trainingEntity = trainingMapper.toEntity(training);
        TrainingEntity newTrainingEntity =
                trainingRepository.save(trainingMapper.partialUpdate(trainingEntity, oldTrainingEntity));
        return trainingMapper.toModel(newTrainingEntity);
    }

    @Override
    public Optional<Training> findById(UUID id) {
        return trainingRepository.findById(id).map(trainingMapper::toModel);
    }

    @Override
    public List<Training> findAll() {
        return this.trainingRepository.findAll().stream()
                .map(trainingMapper::toModel)
                .toList();
    }

    @Override
    public Page<Training> findNearbyTrainings(double latitude, double longitude, double distance, Pageable pageable) {
        return trainingRepository
                .findNearbyTrainings(latitude, longitude, distance, pageable)
                .map(trainingMapper::toModel);
    }

    @Override
    public Page<Training> findAllPaginated(String search, Pageable pageable, UUID partnerId) {
        Specification<TrainingEntity> spec = TrainingSpecification.search(search, partnerId);
        return trainingRepository.findAll(spec, pageable).map(trainingMapper::toModel);
    }

    @Override
    public void deleteById(UUID id) {
        trainingRepository.deleteById(id);
    }

	@Override
	public List<Training> findFavoriteTrainings() {
		return this.trainingRepository.findFavoriteTrainings(true).stream()
				.map(trainingMapper::toModel)
				.toList();
	}
}
