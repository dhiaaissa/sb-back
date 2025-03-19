package com.inspark.sabeel.directory.infrastructure.dto.request;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.shared.entity.Location;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DirectoryRequestDto(
        @NotBlank String name,
        @NotNull DirectoryType type,
        @Email String email,
        Location location,
        String phoneNumber,
        String directoryCity) {}
