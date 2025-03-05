package com.inspark.sabeel.auth.infra.dto.request;

import com.inspark.sabeel.shared.validators.ValidPassword;
import jakarta.validation.constraints.NotBlank;

public record ChangePasswordDto(
        @NotBlank @ValidPassword String currentPassword, @NotBlank @ValidPassword String newPassword) {}
