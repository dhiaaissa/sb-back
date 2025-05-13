package com.inspark.sabeel.purchase.domain.service;


import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.purchase.domain.port.input.PurchaseUseCases;
import com.inspark.sabeel.purchase.domain.port.output.PurchaseRepositoryPort;
import com.inspark.sabeel.shared.annotation.DomainService;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import com.inspark.sabeel.users.infrastructure.dto.response.UserSupportDto;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@DomainService
@RequiredArgsConstructor
public class PurchaseService implements PurchaseUseCases {
	private final PurchaseRepositoryPort purchaseRepositoryPort;

	@Override
	public void addFinancialSupport(UUID userId, UUID financialSupportId, ResourceType type) {
		switch (type) {
			case FINANCIAL_SUPPORT:
				this.purchaseRepositoryPort.addFinancialSupport(userId, financialSupportId);
				break;
			case SOCIAL_SUPPORT:
				this.purchaseRepositoryPort.addSocialSupport(userId, financialSupportId);
				break;
			case PSYCHOLOGICAL_SUPPORT:
				this.purchaseRepositoryPort.addPsychologicalSupport(userId, financialSupportId);
				break;
			default:
				throw new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND);
		}
	}

	@Override
	public List<?> getSupportsByUser(UUID userId, ResourceType type) {
		switch (type) {
			case FINANCIAL_SUPPORT:
				return this.purchaseRepositoryPort.getFinancialSupportsByUser(userId);
			case SOCIAL_SUPPORT:
				return this.purchaseRepositoryPort.getSocialSupportsByUser(userId);
			case PSYCHOLOGICAL_SUPPORT:
				return this.purchaseRepositoryPort.getPsychologicalSupportsByUser(userId);
			default:
				throw new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND);
		}
	}

	@Override
	public User getAllSupportsByUser(UUID userId) {
		return this.purchaseRepositoryPort.getAllSupportsByUser(userId);
	}

	@Override
	public Boolean isExistingFinancialSupportInUser(UUID userId, UUID supportId, ResourceType type) {
		switch (type) {
			case FINANCIAL_SUPPORT:
				return this.purchaseRepositoryPort.isExistingFinancialSupportInUser(userId, supportId);
			case SOCIAL_SUPPORT:
				return this.purchaseRepositoryPort.isExistingSocialSupportInUser(userId, supportId);
			case PSYCHOLOGICAL_SUPPORT:
				return this.purchaseRepositoryPort.isExistingPsychologicalSupportInUser(userId, supportId);
			default:
				throw new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND);
		}
	}


}
