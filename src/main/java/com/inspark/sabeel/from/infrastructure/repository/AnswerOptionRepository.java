package com.inspark.sabeel.from.infrastructure.repository;

import com.inspark.sabeel.from.infrastructure.entities.AnswerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AnswerOptionRepository extends JpaRepository<AnswerEntity, UUID> {
}
