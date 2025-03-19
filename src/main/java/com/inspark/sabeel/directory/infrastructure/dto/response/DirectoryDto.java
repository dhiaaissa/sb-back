package com.inspark.sabeel.directory.infrastructure.dto.response;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.shared.entity.Location;
import java.time.Instant;
import java.util.UUID;

public record DirectoryDto(
        UUID id,
        DirectoryType type,
        String name,
        String email,
        Location location,
        String phoneNumber,
        String directoryCity,
        Instant createdAt,
        Instant updatedAt,
        short version) {}
