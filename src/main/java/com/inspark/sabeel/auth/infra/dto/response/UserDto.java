package com.inspark.sabeel.auth.infra.dto.response;

import com.inspark.sabeel.auth.domain.enums.Role;
import java.util.List;

public record UserDto(
    String id,
    String email,
    String firstName,
    String lastName,
    List<Role> roles,
    Boolean enabled,
    Boolean emailVerified,
    long lastConnexion) {}
