package com.inspark.sabeel.auth.infrastructure.repository;

import com.inspark.sabeel.auth.domain.enums.CodeStatus;
import com.inspark.sabeel.auth.domain.enums.CodeType;
import com.inspark.sabeel.auth.infrastructure.entity.CodeEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodeRepository extends JpaRepository<CodeEntity, UUID> {

  Optional<CodeEntity> findByCode(String code);

  Optional<CodeEntity> findByUserId(UUID userId);

  List<CodeEntity> findByUserIdAndStatusAndType(UUID userId, CodeStatus status, CodeType type);
}
