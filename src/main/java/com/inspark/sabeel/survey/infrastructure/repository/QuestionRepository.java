package com.inspark.sabeel.survey.infrastructure.repository;

import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<QuestionEntity, UUID> {}
