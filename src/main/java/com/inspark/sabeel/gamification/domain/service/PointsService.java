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
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;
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
    return pointsRepositoryPort
        .findPointsByUserId(userId)
        .orElseThrow(
            () ->
                new NotFoundException(
                    NotFoundException.NotFoundExceptionType.POINTS_NOT_FOUND, userId));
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

  private boolean hasCheckedCubeToday(Points points) {
    // Handle case where updatedAt is null
    if (points.getUpdatedAt() == null) {
      return false; // User has not checked the cube today
    }

    // Check if the last updated timestamp is within the current day
    Date lastUpdated = Date.from(points.getUpdatedAt());
    long startOfDay = getStartOfDayTimestamp();
    return lastUpdated.getTime() >= startOfDay;
  }

  private long getStartOfDayTimestamp() {
    // Calculate the start of the current day in milliseconds
    Calendar calendar = Calendar.getInstance();
    calendar.set(Calendar.HOUR_OF_DAY, 0);
    calendar.set(Calendar.MINUTE, 0);
    calendar.set(Calendar.SECOND, 0);
    calendar.set(Calendar.MILLISECOND, 0);
    return calendar.getTimeInMillis();
  }

  @Override
  public Points checkCubeForToday(UUID userId) {
    // Fetch the user or throw an exception if not found
    User user =
        users
            .findById(userId)
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    // Retrieve existing points or initialize a new record
    Points points =
        pointsRepositoryPort.findPointsByUserId(userId).orElseGet(() -> initializeNewPoints(user));

    // Check if the cube has already been checked today
    if (hasCheckedCubeToday(points)) {
      throw new ExistsException(
          ExistsException.ExistsExceptionType.CUBE_ALREADY_CHECKED_TODAY,
          "You have already checked the cube today.");
    }

    // Calculate streak dynamically
    int streak = calculateStreak(points);

    // Award bonus for 7-day streak
    if (streak == 7) {
      points.setTotalPoints(points.getTotalPoints() + EarnedPoints.SEVEN_DAY_STREAK_BONUS);
    }

    // Update points for the daily challenge
    points.setDailyChallengePoints(
        points.getDailyChallengePoints() + EarnedPoints.DAILY_TASK_POINTS);
    points.setTotalPoints(
        points.getProfileCompletionPoints()
            + points.getSurveyPoints()
            + points.getDailyChallengePoints());
    points.setUpdatedAt(new Date().toInstant());

    // Save the updated Points record
    pointsRepositoryPort.save(points);

    return points;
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
