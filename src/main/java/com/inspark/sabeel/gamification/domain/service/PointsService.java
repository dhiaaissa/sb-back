package com.inspark.sabeel.gamification.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.gamification.domain.constant.EarnedPoints;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.input.PointsUseCase;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.profilling.domain.port.output.EducationPort;
import com.inspark.sabeel.profilling.domain.port.output.UserTrainingPort;
import com.inspark.sabeel.profilling.domain.port.output.WorkExperiencePort;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PointsService implements PointsUseCase {

  private final UserAnswerRepositoryPort userAnswerRepository;
  private final PointsRepositoryPort gameRepository;
  private final Users users;
  private final EducationPort educationRepository;
  private final UserTrainingPort userTrainingRepository;
  private final WorkExperiencePort workExperienceRepository;

  @Override
  public Points getUserPoints(UUID userId) {
    return gameRepository
        .findPointsByUserId(userId)
        .orElseThrow(
            () ->
                new NotFoundException(
                    NotFoundException.NotFoundExceptionType.POINTS_NOT_FOUND, userId));
  }

  @Override
  public List<Points> getAllUsersWithPoints() {
    return gameRepository.findAllUsersWithPoints();
  }
}
