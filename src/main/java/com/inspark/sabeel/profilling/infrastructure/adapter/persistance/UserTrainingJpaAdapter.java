package com.inspark.sabeel.profilling.infrastructure.adapter.persistance;

import com.inspark.sabeel.profilling.domain.model.UserTraining;
import com.inspark.sabeel.profilling.domain.port.output.UserTrainings;
import com.inspark.sabeel.profilling.infrastructure.entity.UserTrainingEntity;
import com.inspark.sabeel.profilling.infrastructure.mapper.UserProfileMapper;
import com.inspark.sabeel.profilling.infrastructure.repository.UserTrainingRepository;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserTrainingJpaAdapter implements UserTrainings {

  private final UserTrainingRepository userTrainingRepository;
  private final UserProfileMapper userProfileMapper;

  @Override
  public UserTraining save(UserTraining userTraining) {
    UserTrainingEntity userTrainingEntity = userProfileMapper.toTrainingEntity(userTraining);
    return userProfileMapper.toTraining(userTrainingRepository.save(userTrainingEntity));
  }

  @Override
  public UserTraining modify(UserTraining userTraining, UUID userId) {
    UserTrainingEntity oldTraining = userTrainingRepository.findByUserId(userId).orElse(null);
    if (oldTraining == null) {
      return save(userTraining);
    }
    UserTrainingEntity userTrainingEntity = userProfileMapper.toTrainingEntity(userTraining);
    UserTrainingEntity updatedTraining =
        userProfileMapper.partialUpdateTraining(userTrainingEntity, oldTraining);
    return userProfileMapper.toTraining(userTrainingRepository.save(updatedTraining));
  }

  @Override
  public UserTraining getByUserId(UUID userId) {
    return userTrainingRepository
        .findByUserId(userId)
        .map(userProfileMapper::toTraining)
        .orElse(null);
  }

  @Override
  public Optional<UserTraining> getById(UUID id) {
    return userTrainingRepository.findById(id).map(userProfileMapper::toTraining);
  }

  @Override
  public void deleteById(UUID id) {
    userTrainingRepository.deleteById(id);
  }
}
