package com.inspark.sabeel.auth.infra.dto.request;

import com.inspark.sabeel.auth.domain.enums.Role;
import com.inspark.sabeel.shared.validators.NotEmptyCollection;
import com.inspark.sabeel.shared.validators.ValidPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

public record SignupDto(
        @Email @NotBlank String email,
        @NotBlank @ValidPassword String password,
        @NotBlank @Size(min = 2, max = 50) String firstName,
        @NotBlank @Size(min = 2, max = 50) String lastName,
        @NotEmptyCollection List<Role> roles) {}
