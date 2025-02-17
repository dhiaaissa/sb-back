package com.inspark.sabeel.codeGenerator.infrastructure.dto.request;

import com.inspark.sabeel.codeGenerator.infrastructure.validation.ValidCode;
import jakarta.validation.constraints.NotNull;

public record VerifyRequest(
        @NotNull
        @ValidCode
        String code
) {
}
