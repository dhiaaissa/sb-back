package com.inspark.sabeel.codegenerator.infrastructure.repository;

import com.inspark.sabeel.codegenerator.domain.enums.PinCodeStatus;
import com.inspark.sabeel.codegenerator.domain.model.Code;
import com.inspark.sabeel.codegenerator.infrastructure.entity.CodeEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CodeRepository extends JpaRepository<CodeEntity, UUID> {
  Optional<CodeEntity> findByCode(String code);

  boolean existsByCode(String code);

  @Query("SELECT COUNT(c) FROM CodeEntity c WHERE c.status = :status")
  Integer countByStatus(PinCodeStatus status);

  List<Code> findByUserId(UUID userId);
}
