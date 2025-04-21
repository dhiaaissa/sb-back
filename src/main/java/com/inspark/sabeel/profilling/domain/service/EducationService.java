package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.gamification.domain.constant.EarnedPoints;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.input.PointsUseCase;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.port.input.EducationUseCases;
import com.inspark.sabeel.profilling.domain.port.output.EducationPort;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EducationService implements EducationUseCases {

  private final EducationPort educationPort;
  private final PointsRepositoryPort pointsRepositoryPort;
  private final Users users;
  private final PointsUseCase pointsUseCase;

  @Override
  public Education save(Education education, UUID userId) {

    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    Education savedEducation = educationPort.save(education, education.getUserId());

    // Check if the education step is completed
    if (savedEducation.getLevelOfEducation() != null
        && savedEducation.getTypeOfEducation() != null) {
		Points points = pointsRepositoryPort
		    .findPointsByUserId(user.getId())
		    .orElseThrow(() ->
		        new NotFoundException(NotFoundException.NotFoundExceptionType.POINTS_NOT_FOUND));
		points.setProfileCompletionPoints(points.getProfileCompletionPoints() + EarnedPoints.POINTS_PER_STEP);

      pointsUseCase.updateProfileCompletionPoints(user.getId(), 200);
    }

    return savedEducation;
  }

  @Override
  public Education getByUserId(UUID userId) {
    return educationPort.getByUserId(userId);
  }

  @Override
  public Education getById(UUID id) {
    return educationPort
        .getById(id)
        .orElseThrow(
            () ->
                new NotFoundException(NotFoundException.NotFoundExceptionType.EDUCATION_NOT_FOUND));
  }

  @Override
  public void deleteById(UUID id) {
    this.getById(id);
    educationPort.deleteById(id);
  }
}
