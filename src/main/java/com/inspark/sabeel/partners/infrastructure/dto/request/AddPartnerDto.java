package com.inspark.sabeel.partners.infrastructure.dto.request;

import com.inspark.sabeel.partners.domain.enums.PartnerCategory;
import com.inspark.sabeel.partners.domain.enums.PartnerType;
import com.inspark.sabeel.shared.entity.Location;
import jakarta.validation.constraints.*;
import java.util.List;

public record AddPartnerDto(
        @NotNull(message = "Name is required")
                @NotBlank(message = "Name cannot be blank")
                @Size(min = 3, message = "Name must be at least 3 characters long")
                String name,
        @NotNull(message = "Location is required") Location location,
        @NotNull(message = "Partner City is required") String partnerCity,
        @NotNull(message = "Contact name is required")
                @NotBlank(message = "Contact name cannot be blank")
                @Size(min = 2, message = "Contact name must be at least 2 characters long")
                String contactName,
        @NotNull(message = "Contact occupation is required") @NotBlank(message = "Contact occupation cannot be blank")
                String contactOccupation,
        @NotNull(message = "Contact phone number is required")
                @NotBlank(message = "Contact phone number cannot be blank")
                @Pattern(regexp = "\\d{8}", message = "Contact phone number must be exactly 8 digits long")
                String contactPhone,
        @NotNull(message = "Contact email is required")
                @NotBlank(message = "Contact email cannot be blank")
                @Email(message = "Invalid email address")
                String contactEmail,
        @NotNull(message = "Category is required") PartnerCategory category,
        @NotNull(message = "Type is required") PartnerType type,
        @NotNull(message = "Field is required") @NotBlank(message = "Field cannot be blank") String field,
        @NotNull(message = "Geographic coverage is required") @NotBlank(message = "Geographic coverage cannot be blank")
                String geographicCoverage,
        @NotEmpty(message = "At least one support type is required")
                List<
                                @NotNull(message = "Support type cannot be null")
                                @NotBlank(message = "Support type cannot be blank") String>
                        supportTypes,
        @NotNull(message = "Equal opportunity policy is required")
                @NotBlank(message = "Equal opportunity policy cannot be blank")
                String equalOpportunityPolicy,
        @NotNull(message = "Plans to hire next year is required")
                @NotBlank(message = "Plans to hire next year cannot be blank")
                String plansToHireNextYear,
        @NotNull(message = "User status is required") Boolean isUser) {}
