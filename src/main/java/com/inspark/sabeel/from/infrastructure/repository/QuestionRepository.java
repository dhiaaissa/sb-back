package com.inspark.sabeel.from.infrastructure.repository;

import com.inspark.sabeel.from.infrastructure.entities.QuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuestionRepository extends JpaRepository<QuestionEntity, UUID> {
}
