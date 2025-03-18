package com.inspark.sabeel.users.infrastructure.dto.request;

import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.domain.enums.Gender;
import jakarta.annotation.Nullable;
import java.time.LocalDate;
import java.util.UUID;

public record UpdateProfileRequest(
        UUID id,
        String firstName,
        String lastName,
        @Nullable String phoneNumber,
        @Nullable LocalDate dateOfBirth,
        @Nullable Gender gender,
        Location location) {}
