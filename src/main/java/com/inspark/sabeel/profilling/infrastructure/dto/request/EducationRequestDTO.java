package com.inspark.sabeel.profilling.infrastructure.dto.request;

import com.inspark.sabeel.partners.domain.enums.DiplomaType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EducationRequestDTO(
        @NotNull(message = "Level of education is required") @NotBlank(message = "Level of education is required")
                String levelOfEducation,
        DiplomaType typeOfEducation) {}
