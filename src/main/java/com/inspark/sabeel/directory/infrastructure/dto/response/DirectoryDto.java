package com.inspark.sabeel.directory.infrastructure.dto.response;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import java.time.Instant;
import java.util.UUID;

public record DirectoryDto(
        UUID id,
        DirectoryType type,
        String name,
        String email,
        String address,
        String phoneNumber,
        String city,
        Instant createdAt,
        Instant updatedAt,
        short version) {}
