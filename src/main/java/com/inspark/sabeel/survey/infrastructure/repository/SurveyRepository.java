package com.inspark.sabeel.survey.infrastructure.repository;

import com.inspark.sabeel.survey.infrastructure.entities.SurveyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SurveyRepository extends JpaRepository<SurveyEntity, UUID> {
    List<SurveyEntity> findByCategory(String category);
}
