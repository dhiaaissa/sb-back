package com.inspark.sabeel.users.infrastructure.repository;

import com.inspark.sabeel.users.infrastructure.entity.AdminEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface AdminRepository extends JpaRepository<AdminEntity, UUID>, JpaSpecificationExecutor<UserEntity> {

    AdminEntity findByEmail(String email);
}
