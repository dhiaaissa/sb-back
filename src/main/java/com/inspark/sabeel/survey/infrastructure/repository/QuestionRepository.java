package com.inspark.sabeel.survey.infrastructure.repository;

import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<QuestionEntity, UUID> {
    List<QuestionEntity> findBySurveyId(UUID surveyId);

    Optional<QuestionEntity> findBySurveyIdAndOrder(UUID surveyId, Integer order);
}
