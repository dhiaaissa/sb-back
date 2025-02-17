package com.inspark.sabeel.codeGenerator.infrastructure.repository;

import com.inspark.sabeel.codeGenerator.infrastructure.entity.CodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CodeRepository extends JpaRepository<CodeEntity, UUID> {
    Optional<CodeEntity> findByCode(String code);

    boolean existsByCode(String code);
}
