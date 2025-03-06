package com.inspark.sabeel.auth.infra.dto.response;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.auth.domain.enums.Role;
import java.time.Instant;
import java.util.List;

public record UserDto(
        String id,
        String email,
        String firstName,
        String lastName,
        String fullName,
        String username,
        List<Role> roles,
        Locale locale,
        String phoneNumber,
        String profilePicture,
        Boolean enabled,
        Boolean emailVerified,
        Instant createdAt) {}
