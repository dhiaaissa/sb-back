package com.inspark.sabeel.auth.infra.dto.response;

import com.inspark.sabeel.auth.domain.enums.Role;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public record UserDto(
    String id,
    String email,
    String firstName,
    String lastName,
    List<Role> roles,
    Boolean enabled,
    Boolean emailVerified,
    Instant createdAt,
    Map<String, List<String>> attributes) {}
