package com.inspark.sabeel.users.infrastructure.dto.response;

import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.FinancialSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.PsychologicalSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.SocialSupportResponseDto;

import java.util.List;
import java.util.UUID;

public record UserSupportDto(
    UUID id,
    List<SocialSupportResponseDto> socialSupports,
    List<FinancialSupportResponseDto> financialSupports,
    List<PsychologicalSupportResponseDto> psychologicalSupports
) {}
