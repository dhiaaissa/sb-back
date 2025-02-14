package com.inspark.sabeel.codeGenerator.infrastructure.repository;

import com.inspark.sabeel.codeGenerator.infrastructure.entity.PINCodeEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PINCodeRepository extends JpaRepository<PINCodeEntity, UUID> {
  boolean existsByCode(String code);

  Optional<PINCodeEntity> findByCode(String code);
}
