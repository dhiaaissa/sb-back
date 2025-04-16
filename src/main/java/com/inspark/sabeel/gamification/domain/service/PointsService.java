package com.inspark.sabeel.gamification.domain.service;

import com.inspark.sabeel.exception.ExistsException;
import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.gamification.domain.constant.EarnedPoints;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.input.PointsUseCase;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.profilling.domain.port.output.EducationPort;
import com.inspark.sabeel.profilling.domain.port.output.UserTrainingPort;
import com.inspark.sabeel.profilling.domain.port.output.WorkExperiencePort;
import com.inspark.sabeel.survey.domain.port.output.UserAnswerRepositoryPort;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PointsService implements PointsUseCase {

  private final UserAnswerRepositoryPort userAnswerRepository;
  private final PointsRepositoryPort pointsRepositoryPort;
  private final Users users;
  private final EducationPort educationRepository;
  private final UserTrainingPort userTrainingRepository;
  private final WorkExperiencePort workExperienceRepository;

  @Override
  public Points getUserPoints(UUID userId) {
    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    return pointsRepositoryPort
        .findPointsByUserId(user.getId())
        .orElseGet(() -> initializeNewPoints(user));
  }

  @Override
  public List<Points> getAllUsersWithPoints() {
    return pointsRepositoryPort.findAllUsersWithPoints();
  }

  @Override
  public void updateProfileCompletionPoints(UUID userId, int profileScore) {
    // Retrieve existing points or initialize a new record
    Points points =
        pointsRepositoryPort
            .findPointsByUserId(userId)
            .orElseGet(
                () -> {
                  User user =
                      users
                          .findById(userId)
                          .orElseThrow(
                              () ->
                                  new NotFoundException(
                                      NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));
                  return initializeNewPoints(user);
                });

    // Check if the profile completion points match the given score
    if (points.getProfileCompletionPoints() != profileScore) {
      points.setProfileCompletionPoints(
          points.getProfileCompletionPoints() + EarnedPoints.POINTS_PER_STEP);

      points.setTotalPoints(
          points.getProfileCompletionPoints()
              + points.getSurveyPoints()
              + points.getDailyChallengePoints());

      // Save the updated points
      pointsRepositoryPort.save(points);
    }
  }

  @Override
  public Points initializeNewPoints(User user) {
    Points newPoints = new Points();
    newPoints.setUser(user);
    newPoints.setTotalPoints(0);
    newPoints.setDailyChallengePoints(0);
    newPoints.setProfileCompletionPoints(0);
    newPoints.setSurveyPoints(0);
    newPoints.setUpdatedAt(new Date().toInstant()); // Initialize with the current timestamp
    return pointsRepositoryPort.save(newPoints);
  }

  @Override
  public Points checkCubeForToday(UUID userId) {
    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    Points points =
        pointsRepositoryPort.findPointsByUserId(userId).orElseGet(() -> initializeNewPoints(user));

    if (hasCheckedCubeToday(points)) {
      throw new ExistsException(
          ExistsException.ExistsExceptionType.CUBE_ALREADY_CHECKED_TODAY,
          "You have already checked the cube today.");
    }

    int streak = calculateStreak(points);

    if (streak == 7) {
      points.setTotalPoints(points.getTotalPoints() + EarnedPoints.SEVEN_DAY_STREAK_BONUS);
    }

    points.setDailyChallengePoints(
        points.getDailyChallengePoints() + EarnedPoints.DAILY_TASK_POINTS);
    points.setTotalPoints(
        points.getProfileCompletionPoints()
            + points.getSurveyPoints()
            + points.getDailyChallengePoints());
    points.setUpdatedAt(new Date().toInstant());

    pointsRepositoryPort.save(points);

    return points;
  }

  private boolean hasCheckedCubeToday(Points points) {
    if (points.getUpdatedAt() == null) {
      return false;
    }

    Date lastUpdated = Date.from(points.getUpdatedAt());
    Date startOfDay = getStartOfDay();

    System.out.println("Last Updated: " + lastUpdated);
    System.out.println("Start of Day: " + startOfDay);

    return !lastUpdated.before(startOfDay);
  }

  private Date getStartOfDay() {
    Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
    calendar.set(Calendar.HOUR_OF_DAY, 0);
    calendar.set(Calendar.MINUTE, 0);
    calendar.set(Calendar.SECOND, 0);
    calendar.set(Calendar.MILLISECOND, 0);
    return calendar.getTime();
  }

  private int calculateStreak(Points points) {
    if (points.getUpdatedAt() == null) {
      return 1; // Start streak if no previous record
    }

    int streak = 1;
    Date lastUpdated = Date.from(points.getUpdatedAt());
    Calendar calendar = Calendar.getInstance();

    // Check consecutive days
    while (true) {
      calendar.setTime(lastUpdated);
      calendar.add(Calendar.DAY_OF_YEAR, 1); // Move to the next day
      if (calendar.getTime().before(new Date())) {
        streak++;
        lastUpdated = calendar.getTime();
      } else {
        break;
      }
    }

    return streak;
  }
}
