package com.inspark.sabeel.users.infrastructure.dto.response;

import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record UserDto(
        UUID id,
        String email,
        String fullName,
        String firstName,
        String lastName,
        String profilePicture,
        String phoneNumber,
        String secondaryPhoneNumber,
        LocalDate dateOfBirth,
        Gender gender,
        NotificationPreference notificationPreference,
		double profilingProgress,
		List<String>missingFields,
		List<String> filledFields,
        String maritalStatus,
        String villageName,
        Location location,
        Instant createdAt,
        Instant updatedAt,
        short version) {}
