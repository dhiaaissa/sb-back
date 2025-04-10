package com.inspark.sabeel.survey.infrastructure.repository;

import com.inspark.sabeel.survey.infrastructure.entities.SurveyEntity;
import com.inspark.sabeel.survey.infrastructure.entities.UserAnswerEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserAnswerJpaRepository extends JpaRepository<UserAnswerEntity, UUID> {

  List<UserAnswerEntity> findByUserId(UUID userId);

  List<UserAnswerEntity> findByUser_IdAndQuestion_Survey_Id(UUID userId, UUID surveyId);

  @Query(
      "SELECT ua.survey FROM UserAnswerEntity ua "
          + "WHERE ua.user.id = :userId AND ua.survey.category = 'Psychology' "
          + "ORDER BY ua.createdAt DESC")
  Optional<SurveyEntity> findLatestPsychologicalSurveyAnsweredByUser(@Param("userId") UUID userId);
}
