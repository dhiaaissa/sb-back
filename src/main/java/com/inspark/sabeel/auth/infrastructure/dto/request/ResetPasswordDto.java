package com.inspark.sabeel.auth.infrastructure.dto.request;

import com.inspark.sabeel.shared.validators.ValidPassword;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import static com.inspark.sabeel.shared.Constants.CODE_LENGTH;

public record ResetPasswordDto(
    @Min(value = CODE_LENGTH, message = "Code must be at least {] characters long" + CODE_LENGTH)
        @NotBlank(message = "Code is required")
        String code,
    @NotNull(message = "Password is required")
        @NotBlank(message = "Password is required")
        @ValidPassword
        String password,
    @NotNull(message = "Password is required")
        @NotBlank(message = "Password is required")
        @ValidPassword
        String confirmPassword) {}
