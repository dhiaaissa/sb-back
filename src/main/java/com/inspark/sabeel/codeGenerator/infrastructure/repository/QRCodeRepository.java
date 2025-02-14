package com.inspark.sabeel.codeGenerator.infrastructure.repository;

import com.inspark.sabeel.codeGenerator.infrastructure.entity.QRCodeEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QRCodeRepository extends JpaRepository<QRCodeEntity, UUID> {}
