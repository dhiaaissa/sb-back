package com.inspark.sabeel.codeGenerator.Infrastructure.Repository.SpringDataJpa;

import com.inspark.sabeel.codeGenerator.Infrastructure.Entity.PINCodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataPINCodeRepository extends JpaRepository<PINCodeEntity, Long> {
    boolean existsByCode(Integer code);
    Optional<PINCodeEntity> findByCode(Integer code);
}