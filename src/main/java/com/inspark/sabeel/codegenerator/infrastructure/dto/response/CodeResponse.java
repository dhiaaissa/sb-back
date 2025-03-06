package com.inspark.sabeel.codegenerator.infrastructure.dto.response;

import com.inspark.sabeel.codegenerator.domain.enums.PinCodeStatus;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public record CodeResponse(
        UUID id,
        String code,
        LocalDateTime expirationDate,
        Short validityPeriodInMonths,
        UUID userId,
        String imageUrl,
        PinCodeStatus status,
        LocalDateTime activatedAt,
        Instant createdAt,
        Instant updatedAt) {}
