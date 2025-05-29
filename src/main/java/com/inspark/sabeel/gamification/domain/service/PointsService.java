package com.inspark.sabeel.gamification.domain.service;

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
import java.time.Instant;
import java.time.temporal.ChronoUnit;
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
    Points points =
        pointsRepositoryPort
            .findPointsByUserId(user.getId())
            .orElseGet(() -> initializeNewPoints(user));
    updateJourneyCheckInStatus(points);
    return points;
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
    newPoints.setIsJourneyCheckedIn(Boolean.FALSE);
    newPoints.setDailyCheckout(Date.from(Instant.now().minus(1, ChronoUnit.DAYS)));
    return pointsRepositoryPort.save(newPoints);
  }

  @Override
  public Points calculateResourcesScore(Points points, int resourcesScore) {
    points =
        pointsRepositoryPort
            .findPointsByUserId(points.getUser().getId())
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.POINTS_NOT_FOUND));

    if (points.getTotalPoints() < resourcesScore) {
      throw new NotFoundException(NotFoundException.NotFoundExceptionType.INSUFFICIENT_POINTS);
    }
    points.setTotalPoints(points.getTotalPoints() - resourcesScore);
    pointsRepositoryPort.save(points);
    return points;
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
      return points;
    }

    points.setDailyCheckout(Date.from(Instant.now()));
    points.setIsJourneyCheckedIn(Boolean.TRUE);

    int currentStreak = points.getStreakOfDays();

    points.setDailyChallengePoints(
        points.getDailyChallengePoints() + EarnedPoints.DAILY_TASK_POINTS);

    points.setTotalPoints(points.getTotalPoints() + EarnedPoints.DAILY_TASK_POINTS);

    if (currentStreak == 7) {
      points.setTotalPoints(points.getTotalPoints() + EarnedPoints.SEVEN_DAY_STREAK_BONUS);
    }

    int newStreak = calculateStreak(points);
    points.setStreakOfDays(newStreak);
    pointsRepositoryPort.save(points);
    return points;
  }

  private boolean hasCheckedCubeToday(Points points) {
    if (points.getDailyCheckout() == null) {
      return false;
    }

    Date lastUpdated = Date.from(points.getDailyCheckout().toInstant());
    Date startOfDay = getStartOfDay();

    return !lastUpdated.before(startOfDay);
  }

  private Date getStartOfDay() {
    Calendar calendar = Calendar.getInstance();
    calendar.setTime(new Date());
    // Reset to start of current day
    calendar.set(Calendar.HOUR_OF_DAY, 0);
    calendar.set(Calendar.MINUTE, 0);
    calendar.set(Calendar.SECOND, 0);
    calendar.set(Calendar.MILLISECOND, 0);
    return calendar.getTime();
  }

  private int calculateStreak(Points points) {
    if (points.getDailyCheckout() == null) {
      return 1;
    }

    int currentStreak = points.getStreakOfDays();
    int newStreak = currentStreak >= 7 ? 1 : currentStreak + 1;

    return newStreak;
  }

  private void updateJourneyCheckInStatus(Points points) {
    if (Boolean.TRUE.equals(points.getIsJourneyCheckedIn())) {
      Date todayStart = getStartOfDay();
      if (points.getDailyCheckout().before(todayStart)) {
        points.setIsJourneyCheckedIn(Boolean.FALSE);
        pointsRepositoryPort.save(points);
      }
    }
  }
}
