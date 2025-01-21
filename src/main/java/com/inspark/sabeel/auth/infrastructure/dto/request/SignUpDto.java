package com.inspark.sabeel.auth.infrastructure.dto.request;

import com.inspark.sabeel.shared.validators.NotEmptyCollection;
import com.inspark.sabeel.shared.validators.ValidPassword;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.infrastructure.entity.PhoneNumber;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.UUID;

public record SignUpDto(
    @Email(message = "Invalid email address")
        @NotNull(message = "Email is required")
        @NotBlank(message = "Email is required")
        String email,
    @NotNull(message = "Password is required")
        @NotBlank(message = "Password is required")
        @ValidPassword
        String password,
    @NotNull(message = "Password Confirmation is required")
        @NotBlank(message = "Password Confirmation is required")
        @ValidPassword
        String confirmPassword,
    @NotNull(message = "First name is required")
        @NotBlank(message = "First name is required")
        @Size(min = 2, message = "First name must be at least 2 characters long")
        String firstName,
    @NotNull(message = "Last name is required")
        @NotBlank(message = "Last name is required")
        @Size(min = 2, message = "Last name must be at least 2 characters long")
        String lastName,
    PhoneNumber phoneNumber,
    @Size(max = 255, message = "Address must be less than 255 characters") @Nullable String address,
    @Size(max = 100, message = "Country must be less than 100 characters") @Nullable String country,
    @Nullable Gender gender,
    @NotEmptyCollection(message = "Thematics are required") List<UUID> preferredThematics,
    boolean agreedToTerms,
    boolean agreedToNewsletter,
    @Nullable String recaptchaToken) {}
