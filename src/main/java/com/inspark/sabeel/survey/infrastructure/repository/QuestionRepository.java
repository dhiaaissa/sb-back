package com.inspark.sabeel.survey.infrastructure.repository;

import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuestionRepository extends JpaRepository<QuestionEntity, UUID> {}
