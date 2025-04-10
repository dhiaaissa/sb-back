package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.gamification.domain.constant.EarnedPoints;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.profilling.domain.model.UserConstraint;
import com.inspark.sabeel.profilling.domain.port.input.UserConstraintUseCases;
import com.inspark.sabeel.profilling.domain.port.output.UserConstraintPort;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserConstraintService implements UserConstraintUseCases {

  private final UserConstraintPort userConstraintPort;
  private final PointsRepositoryPort pointsRepositoryPort;
  private final Users users;

  @Override
  public UserConstraint save(UserConstraint userConstraint) {
    // Fetch the user to ensure it exists
    User user =
        users
            .findById(userConstraint.getUserId())
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    // Save the user constraint
    UserConstraint savedUserConstraint =
        userConstraintPort.save(userConstraint, userConstraint.getUserId());

    // Check if the user constraint step is completed by verifying required fields
    if (savedUserConstraint != null
        && savedUserConstraint.getConstraintsType() != null
        && savedUserConstraint.getAvailabilityType() != null) {

      // Award points for the user constraint step
      Points points =
          pointsRepositoryPort
              .findPointsByUserId(savedUserConstraint.getUserId())
              .orElseGet(() -> new Points(user, 0, 0, 0, 0));
      points.setProfileCompletionPoints(
          points.getProfileCompletionPoints() + EarnedPoints.POINTS_PER_STEP);

      points.setTotalPoints(
          points.getProfileCompletionPoints()
              + points.getSurveyPoints()
              + points.getDailyChallengePoints());

      pointsRepositoryPort.savePoints(points);
    }
    return savedUserConstraint;
  }

  @Override
  public UserConstraint getByUserId(UUID userId) {
    return userConstraintPort.getByUserId(userId);
  }

  @Override
  public UserConstraint getById(UUID id) {
    return userConstraintPort
        .getById(id)
        .orElseThrow(
            () ->
                new NotFoundException(
                    NotFoundException.NotFoundExceptionType.USER_CONSTRAINT_NOT_FOUND));
  }

  @Override
  public void deleteById(UUID id) {
    this.getById(id);
    userConstraintPort.deleteById(id);
  }
}
