package com.inspark.sabeel.purchase.domain.service;


import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.exception.UnexpectedException;
import com.inspark.sabeel.gamification.domain.model.Points;
import com.inspark.sabeel.gamification.domain.port.input.PointsUseCase;
import com.inspark.sabeel.gamification.domain.port.output.PointsRepositoryPort;
import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.Resource;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.partners.domain.port.output.Resources;
import com.inspark.sabeel.purchase.domain.port.input.PurchaseUseCases;
import com.inspark.sabeel.purchase.domain.port.output.PurchaseRepositoryPort;
import com.inspark.sabeel.shared.annotation.DomainService;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.domain.port.output.Users;
import com.inspark.sabeel.users.infrastructure.dto.response.UserSupportDto;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.inspark.sabeel.partners.domain.enums.ResourceType.*;

@DomainService
@RequiredArgsConstructor
public class PurchaseService implements PurchaseUseCases {
	private final PurchaseRepositoryPort purchaseRepositoryPort;
	private final Resources resources;
	private final PointsRepositoryPort pointsRepositoryPort;
	private final PointsUseCase pointsService;

	@Override
	public void addSupport(UUID userId, UUID supportId, ResourceType type) {
		int resourceScore;
		Optional<Resource> resourceOptional;
		switch (type) {
			case FINANCIAL_SUPPORT:
				resourceOptional = resources.getById(supportId, FINANCIAL_SUPPORT);
				break;
			case SOCIAL_SUPPORT:
				resourceOptional = resources.getById(supportId, SOCIAL_SUPPORT);
				break;
			case PSYCHOLOGICAL_SUPPORT:
				resourceOptional = resources.getById(supportId, PSYCHOLOGICAL_SUPPORT);
				break;
			default:
				throw new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND);
		}
		Resource resource = resourceOptional.orElseThrow(() ->
			new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND));
		if (resource.getScore() == null) {
			throw new IllegalStateException("Le score de cette ressource n'est pas défini.");
		}
		resourceScore = resource.getScore();
		Points userPoints = pointsService.getUserPoints(userId);
		try {
			pointsService.calculateResourcesScore(userPoints, resourceScore);
			switch (type) {
				case FINANCIAL_SUPPORT:
					this.purchaseRepositoryPort.addFinancialSupport(userId, supportId);
					break;
				case SOCIAL_SUPPORT:
					this.purchaseRepositoryPort.addSocialSupport(userId, supportId);
					break;
				case PSYCHOLOGICAL_SUPPORT:
					this.purchaseRepositoryPort.addPsychologicalSupport(userId, supportId);
					break;
				default:
					throw new NotFoundException(NotFoundException.NotFoundExceptionType.RESOURCE_NOT_FOUND);
			}

		} catch (IllegalArgumentException e) {
			throw new UnexpectedException(UnexpectedException.UnexpectedExceptionType.SYSTEM_ERROR);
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
	public Boolean isExistingSupportInUser(UUID userId, UUID supportId, ResourceType type) {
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
