package com.inspark.sabeel.auth.infrastructure.repository;

import com.inspark.sabeel.auth.domain.enums.RoleType;
import com.inspark.sabeel.auth.infrastructure.entity.RoleEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, UUID> {
  RoleEntity findByName(RoleType name);
}
