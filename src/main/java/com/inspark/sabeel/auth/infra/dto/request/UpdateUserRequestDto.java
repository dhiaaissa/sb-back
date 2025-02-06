package com.inspark.sabeel.auth.infra.dto.request;

import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.shared.validators.NotEmptyCollection;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record UpdateUserRequestDto(
    @NotBlank String id,
    @Email @NotBlank String email,
    @NotBlank @Size(min = 2, max = 50) String firstName,
    @NotBlank @Size(min = 2, max = 50) String lastName,
    @NotEmptyCollection List<Role> roles,
    @NotNull Boolean enabled,
    @NotNull Boolean emailVerified) {}
