package com.inspark.sabeel.codeGenerator.infrastructure.dto.Response;

import java.time.LocalDateTime;
import java.util.UUID;

public record PINCodeResponse(UUID id, Integer code, LocalDateTime expirationDate, boolean used) {}
