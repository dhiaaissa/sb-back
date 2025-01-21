package com.inspark.sabeel.users.infrastructure.repository;

import com.inspark.sabeel.auth.infrastructure.entity.RoleEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntityForNotification;
import com.inspark.sabeel.users.infrastructure.entity.UserEntityInfo;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository
    extends JpaRepository<UserEntity, UUID>, JpaSpecificationExecutor<UserEntity> {
  Optional<UserEntity> findByEmail(String email);

  List<UserEntityForNotification> findByRolesContainingAndEnabledTrue(RoleEntity role);

  List<UserEntity> findAllByAccountLockedTrue();

  @Query("SELECT u FROM UserEntity u WHERE u.id = :id AND u.accountLocked = false")
  Optional<UserEntityInfo> findByIdForProfile(UUID id);
}
