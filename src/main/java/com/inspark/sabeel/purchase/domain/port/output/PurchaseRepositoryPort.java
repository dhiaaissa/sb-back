package com.inspark.sabeel.purchase.domain.port.output;

import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.users.domain.model.User;

import java.util.List;
import java.util.UUID;

public interface PurchaseRepositoryPort {
	void addFinancialSupport(UUID userId, UUID financialSupportId);
	void addSocialSupport(UUID userId, UUID socialSupportId);
	void addPsychologicalSupport(UUID userId, UUID psychologicalSupportId);

	List<FinancialSupport> getFinancialSupportsByUser(UUID userId);
	List<SocialSupport> getSocialSupportsByUser(UUID userId);
	List<PsychologicalSupport> getPsychologicalSupportsByUser(UUID userId);


	Boolean isExistingFinancialSupportInUser( UUID userId, UUID financialSupportId);
	Boolean isExistingSocialSupportInUser( UUID userId, UUID socialSupportId);
	Boolean isExistingPsychologicalSupportInUser( UUID userId, UUID psychologicalSupportId);


	User getAllSupportsByUser(UUID userId);
}
