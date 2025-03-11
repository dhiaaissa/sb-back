package com.inspark.sabeel.partners.infrastructure.dto.request;

import com.inspark.sabeel.partners.domain.enums.AudienceType;
import com.inspark.sabeel.partners.domain.enums.DiplomaType;
import com.inspark.sabeel.partners.domain.enums.EmploymentType;
import com.inspark.sabeel.partners.domain.enums.JobOfferType;
import com.inspark.sabeel.shared.entity.Location;
import jakarta.annotation.Nullable;
import java.util.UUID;

public record AddJobOfferDto(
        @Nullable UUID id,
        String title,
        String description,
        String domain,
        AudienceType targetAudience,
        EmploymentType employmentType,
        Integer score,
        Location location,
        JobOfferType jobOfferType,
        DiplomaType requiredDiploma) {}
