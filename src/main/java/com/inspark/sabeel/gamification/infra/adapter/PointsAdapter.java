package com.inspark.sabeel.gamification.infra.adapter;

import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.gamification.infra.entities.PointsEntity;
import com.inspark.sabeel.gamification.infra.mapper.PointsMapper;
import com.inspark.sabeel.gamification.infra.repository.PointsRepository;
import com.inspark.sabeel.users.domain.port.output.Users;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Transactional
public class PointsAdapter implements PointsRepositoryPort {

  private final PointsRepository pointsRepository;
  private final PointsMapper pointsMapper;
  private final Users users;

  @Override
  public Points save(Points points) {
    // Check if points already exist for the user
    Optional<PointsEntity> existingPoints = pointsRepository.findByUserId(points.getUser().getId());

    PointsEntity pointsEntity;
    if (existingPoints.isPresent()) {
      // Update the existing points
      pointsEntity = existingPoints.get();
      pointsEntity.setSurveyPoints(points.getSurveyPoints());
      pointsEntity.setProfileCompletionPoints(points.getProfileCompletionPoints());
      pointsEntity.setDailyChallengePoints(points.getDailyChallengePoints());
      pointsEntity.setTotalPoints(points.getTotalPoints());
      pointsEntity.setDailyCheckout(points.getDailyCheckout());
      pointsEntity.setIsJourneyCheckedIn(points.getIsJourneyCheckedIn());
      pointsEntity.setStreakOfDays(points.getStreakOfDays());

    } else {
      // Create a new points entry
      pointsEntity = pointsMapper.toPointsEntity(points);
    }

    PointsEntity savedEntity = pointsRepository.save(pointsEntity);
    return pointsMapper.toPoints(savedEntity);
  }

  @Override
  public Optional<Points> findPointsByUserId(UUID userId) {
    return users
        .findById(userId)
        .flatMap(user -> pointsRepository.findByUserId(user.getId()))
        .map(pointsMapper::toPoints);
  }

  @Override
  public List<Points> findAllUsersWithPoints() {
    List<PointsEntity> pointsEntities = pointsRepository.findAll();
    return pointsEntities.stream().map(pointsMapper::toPoints).collect(Collectors.toList());
  }
}
