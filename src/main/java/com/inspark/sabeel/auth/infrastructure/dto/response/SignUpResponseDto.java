package com.inspark.sabeel.auth.infrastructure.dto.response;

import com.inspark.sabeel.users.infrastructure.entity.PhoneNumber;
import java.util.List;
import java.util.UUID;

public record SignUpResponseDto(
    UUID id,
    String email,
    String firstName,
    String lastName,
    PhoneNumber phoneNumber,
    boolean enabled,
    boolean emailVerified,
    boolean accountLocked,
    List<String> roles) {}
