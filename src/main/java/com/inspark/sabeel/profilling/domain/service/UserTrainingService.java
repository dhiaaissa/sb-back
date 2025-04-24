package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.gamification.domain.constant.EarnedPoints;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.input.PointsUseCase;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.profilling.domain.model.UserTraining;
import com.inspark.sabeel.profilling.domain.port.input.UserTrainingUseCases;
import com.inspark.sabeel.profilling.domain.port.output.UserTrainingPort;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserTrainingService implements UserTrainingUseCases {

  private final UserTrainingPort userTrainingPort;
  private final PointsUseCase pointsUseCase;
  private final Users users;
  private final PointsRepositoryPort pointsRepositoryPort;

  @Override
  public UserTraining save(UserTraining userTraining) {
    // Fetch the user to ensure it exists
    User user =
        users
            .findById(userTraining.getUserId())
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    // Save the user training
    UserTraining savedUserTraining = userTrainingPort.save(userTraining, userTraining.getUserId());

    // Check if the user training step is completed by verifying required fields
    if (savedUserTraining != null
        && savedUserTraining.getHasTraining() != null
        && savedUserTraining.getTrainingName() != null
        && savedUserTraining.getObtainedTrainingLevel() != null
        && savedUserTraining.getHasDesiredTraining() != null
        && savedUserTraining.getDesiredTrainingName() != null) {

      Points points =
          pointsRepositoryPort
              .findPointsByUserId(user.getId())
              .orElseThrow(
                  () ->
                      new NotFoundException(
                          NotFoundException.NotFoundExceptionType.POINTS_NOT_FOUND));
      points.setProfileCompletionPoints(
          points.getProfileCompletionPoints() + EarnedPoints.POINTS_PER_STEP);
      pointsUseCase.updateProfileCompletionPoints(user.getId(), 400);
    }

    return savedUserTraining;
  }

  @Override
  public UserTraining getByUserId(UUID userId) {
    return userTrainingPort.getByUserId(userId);
  }

  @Override
  public UserTraining getById(UUID id) {
    return userTrainingPort
        .getById(id)
        .orElseThrow(
            () ->
                new NotFoundException(NotFoundException.NotFoundExceptionType.TRAINING_NOT_FOUND));
  }

  @Override
  public void deleteById(UUID id) {
    this.getById(id);
    userTrainingPort.deleteById(id);
  }
}
