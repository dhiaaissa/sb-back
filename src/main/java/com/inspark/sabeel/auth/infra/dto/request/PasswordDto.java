package com.inspark.sabeel.auth.infra.dto.request;

import com.inspark.sabeel.shared.validators.ValidPassword;
import jakarta.validation.constraints.NotBlank;

public record PasswordDto(@NotBlank @ValidPassword String password) {}
