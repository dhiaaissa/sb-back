package com.inspark.sabeel.codeGenerator.infrastructure.dto.response;

import com.inspark.sabeel.codeGenerator.domain.enums.PinCodeStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record CodeResponse(
        UUID id,
        String code,
        LocalDateTime expirationDate,
        Integer duration,
        String imageUrl,
        PinCodeStatus pinCodeStatus
) {
}