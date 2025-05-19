package com.inspark.sabeel.partners.infrastructure.dto.request.resources;

import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.shared.entity.Location;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.UUID;

public record AddSocialSupportDto(
        @Nullable UUID id,
        @NotBlank(message = "Name should not be blank")
		@NotNull(message = "Name should not be null")
        @Size(max = 100, message = "Name should not exceed 100 characters")
		String name,
		@Size(max = 255, message = "Description should not exceed 255 characters")
		String description,
         UUID partnerId,
		@Size(max = 100, message = "City should not exceed 100 characters")
		String resourceCity,
         SocialSupportType type,
        @Nullable String offeredServices,
        Location location,
        String organizer,
         @Pattern(regexp = "^(http|https)://.*$", message = "Invalid URL")
		String link,
         LocalDate date,
		Integer score) {}
