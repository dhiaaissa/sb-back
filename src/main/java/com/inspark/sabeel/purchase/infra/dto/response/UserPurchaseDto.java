package com.inspark.sabeel.purchase.infra.dto.response;

import com.inspark.sabeel.partners.infrastructure.dto.response.resources.FinancialSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.PsychologicalSupportResponseDto;
import com.inspark.sabeel.partners.infrastructure.dto.response.resources.SocialSupportResponseDto;

import java.util.List;
import java.util.UUID;

public record UserPurchaseDto(
	UUID id,
	List<FinancialSupportResponseDto>financialSupports,
	List<SocialSupportResponseDto> socialSupports,
	List<PsychologicalSupportResponseDto> psychologicalSupports
){}
