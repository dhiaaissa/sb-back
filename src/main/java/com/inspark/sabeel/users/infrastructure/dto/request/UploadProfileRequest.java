package com.inspark.sabeel.users.infrastructure.dto.request;

import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.MaritalState;
import java.time.LocalDate;
import java.util.UUID;

public record UploadProfileRequest(
        UUID id,
        LocalDate dateOfBirth,
        MaritalState maritalStatus,
        Gender gender,
        String secondaryPhoneNumber,
        String villageName,
        Location location) {}
