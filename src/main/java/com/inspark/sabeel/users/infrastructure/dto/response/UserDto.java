package com.inspark.sabeel.users.infrastructure.dto.response;

import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;

import java.time.Instant;
import java.time.LocalDate;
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
        String maritalStatus,
        String villageName,
        String streetName,
        String address,
        Instant createdAt,
        Instant updatedAt,
        short version
) {
}
