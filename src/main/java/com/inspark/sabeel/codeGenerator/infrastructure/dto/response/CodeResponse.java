package com.inspark.sabeel.codeGenerator.infrastructure.dto.response;

import com.inspark.sabeel.codeGenerator.domain.enums.PinCodeStatus;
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
    Instant createdAt,
    Instant updatedAt) {}
