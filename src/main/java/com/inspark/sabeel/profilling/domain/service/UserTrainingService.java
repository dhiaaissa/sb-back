package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.profilling.domain.model.UserTraining;
import com.inspark.sabeel.profilling.domain.port.input.UserTrainingUseCases;
import com.inspark.sabeel.profilling.domain.port.output.UserTrainings;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserTrainingService implements UserTrainingUseCases {

  private final UserTrainings userTrainings;

  @Override
  public UserTraining save(UserTraining userTraining) {
    return userTrainings.save(userTraining);
  }

  @Override
  public UserTraining modify(UserTraining userTraining, UUID userId) {
    return userTrainings.modify(userTraining, userId);
  }

  @Override
  public UserTraining getByUserId(UUID userId) {
    return userTrainings.getByUserId(userId);
  }

  @Override
  public UserTraining getById(UUID id) {
    return userTrainings
        .getById(id)
        .orElseThrow(
            () ->
                new NotFoundException(NotFoundException.NotFoundExceptionType.TRAINING_NOT_FOUND));
  }

  @Override
  public void deleteById(UUID id) {
    this.getById(id);
    userTrainings.deleteById(id);
  }
}
