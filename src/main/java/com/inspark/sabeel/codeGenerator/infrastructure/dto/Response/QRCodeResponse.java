package com.inspark.sabeel.codeGenerator.infrastructure.dto.Response;

import com.inspark.sabeel.codeGenerator.domain.model.PINCode;

import java.time.LocalDateTime;
import java.util.UUID;

public record QRCodeResponse(
    UUID id, LocalDateTime expirationDate, String imageUrl, PINCode pinCode) {}
