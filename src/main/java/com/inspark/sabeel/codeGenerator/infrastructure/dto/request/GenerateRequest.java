package com.inspark.sabeel.codeGenerator.infrastructure.dto.request;

import com.inspark.sabeel.codeGenerator.infrastructure.validation.ValidAmount;
import com.inspark.sabeel.codeGenerator.infrastructure.validation.ValidMonth;
import jakarta.validation.constraints.NotNull;

public record GenerateRequest(
        @NotNull
        @ValidMonth
        Integer month,

        @NotNull
        @ValidAmount
        Integer amount
) {
}