package com.inspark.sabeel.directory.infrastructure.repository;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.directory.infrastructure.entity.DirectoryEntity;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DirectoryRepository
    extends JpaRepository<DirectoryEntity, UUID>, JpaSpecificationExecutor<DirectoryEntity> {
  List<DirectoryEntity> findAllByType(DirectoryType type);
}
