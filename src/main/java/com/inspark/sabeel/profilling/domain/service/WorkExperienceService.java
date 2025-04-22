package com.inspark.sabeel.profilling.domain.service;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.gamification.domain.constant.EarnedPoints;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.input.PointsUseCase;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.partners.domain.port.output.Skills;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.profilling.domain.port.input.WorkExperienceUseCases;
import com.inspark.sabeel.profilling.domain.port.output.WorkExperiencePort;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WorkExperienceService implements WorkExperienceUseCases {

  private final WorkExperiencePort workExperiencePort;
  private final Users users;
  private final Skills skills;
  private final PointsUseCase pointsUseCase;
  private final PointsRepositoryPort pointsRepositoryPort;

  @Override
  public WorkExperience save(WorkExperience workExperience, Set<Skill> skillsSet, UUID userId) {
    // Fetch the user to ensure it exists
    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    // Update user's skills and increment profile usage count
    user.setSkills(skillsSet);
    skills.incrementProfileUsageCount(skillsSet.stream().toList());
    users.update(user);

    // Save the work experience
    WorkExperience savedWorkExperience = workExperiencePort.save(workExperience, userId);

    // Check if the work experience step is completed by verifying required fields
    if (savedWorkExperience != null
        && savedWorkExperience.getHasWorkExperience() != null
        && savedWorkExperience.getWorkCategory() != null
        && savedWorkExperience.getStartYear() != null
        && savedWorkExperience.getEndYear() != null
        && savedWorkExperience.getHasRelatedWorkTraining() != null
        && savedWorkExperience.getRelatedWorkTraining() != null) {

      Points points =
          pointsRepositoryPort
              .findPointsByUserId(user.getId())
              .orElseThrow(
                  () ->
                      new NotFoundException(
                          NotFoundException.NotFoundExceptionType.POINTS_NOT_FOUND));
      points.setProfileCompletionPoints(
          points.getProfileCompletionPoints() + EarnedPoints.POINTS_PER_STEP);

      pointsUseCase.updateProfileCompletionPoints(user.getId(), 300);
    }

    return savedWorkExperience;
  }

  @Override
  public WorkExperience modify(WorkExperience workExperience, UUID userId) {
    pointsUseCase.updateProfileCompletionPoints(userId, 300);
    return workExperiencePort.save(workExperience, userId);
  }

  @Override
  public WorkExperience getByUserId(UUID userId) {
    return workExperiencePort.getByUserId(userId);
  }

  @Override
  public WorkExperience getById(UUID id) {
    return workExperiencePort
        .getById(id)
        .orElseThrow(
            () ->
                new NotFoundException(
                    NotFoundException.NotFoundExceptionType.WORK_EXPERIENCE_NOT_FOUND));
  }

  @Override
  public void deleteById(UUID id) {
    this.getById(id);
    workExperiencePort.deleteById(id);
  }
}
