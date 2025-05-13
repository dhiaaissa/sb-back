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
        @NotBlank(message = "Description should not be blank")
                @NotNull(message = "Description should not be null")
                @Size(max = 255, message = "Description should not exceed 255 characters")
                String description,
        @NotNull(message = "Partner ID should not be null") UUID partnerId,
        @NotBlank(message = "City should not be blank")
                @Size(max = 100, message = "City should not exceed 100 characters")
                String resourceCity,
        @NotNull(message = "Type should not be null") SocialSupportType type,
        @Nullable String offeredServices,
        @NotNull(message = "Location should not be null") Location location,
        @NotNull(message = "Organizer should not be null") String organizer,
        @NotNull(message = "Link should not be null") @Pattern(regexp = "^(http|https)://.*$", message = "Invalid URL")
                String link,
        @NotNull(message = "Date should not be null") LocalDate date,
		Boolean isFavorite,
		Integer score) {}
