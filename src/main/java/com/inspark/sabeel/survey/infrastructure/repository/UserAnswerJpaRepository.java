package com.inspark.sabeel.survey.infrastructure.repository;

import com.inspark.sabeel.survey.domain.model.SurveyStatus;
import com.inspark.sabeel.survey.infrastructure.entities.UserAnswerEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAnswerJpaRepository extends JpaRepository<UserAnswerEntity, UUID> {

  List<UserAnswerEntity> findByUserId(UUID userId);

  List<UserAnswerEntity> findByUser_IdAndQuestion_Survey_Id(UUID userId, UUID surveyId);
}
