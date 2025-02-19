package com.inspark.sabeel.profilling.infrastructure.repository;

import com.inspark.sabeel.profilling.infrastructure.entity.UserConstraintsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface UserConstraintsRepository extends JpaRepository<UserConstraintsEntity, UUID>, ListCrudRepository<UserConstraintsEntity, UUID> {
}
