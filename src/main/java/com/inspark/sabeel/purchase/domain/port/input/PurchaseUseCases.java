package com.inspark.sabeel.purchase.domain.port.input;

import com.inspark.sabeel.partners.domain.enums.ResourceType;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.dto.response.UserSupportDto;

import java.util.List;
import java.util.UUID;

public interface PurchaseUseCases {

	void addFinancialSupport(UUID userId, UUID supportId, ResourceType type);

	List<?> getSupportsByUser(UUID userId, ResourceType type);

	User getAllSupportsByUser(UUID userId);

	Boolean isExistingFinancialSupportInUser( UUID userId, UUID financialSupportId, ResourceType type);

}
