package com.inspark.sabeel.survey.infrastructure.repository;

import com.inspark.sabeel.survey.domain.model.SurveyCategory;
import com.inspark.sabeel.survey.infrastructure.entities.SurveyEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SurveyRepository extends JpaRepository<SurveyEntity, UUID> {
    List<SurveyEntity> findByCategory(SurveyCategory category);
}
