package com.inspark.sabeel.auth.infra.dto.response;

import com.inspark.sabeel.auth.domain.enums.Role;
import java.util.List;

public record SignUpResponseDto(
    String id, String email, String firstName, String lastName, List<Role> role) {}
