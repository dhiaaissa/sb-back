package com.inspark.sabeel.favorite.domain.model;

import com.inspark.sabeel.partners.domain.model.*;
import com.inspark.sabeel.users.domain.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor

public class Favorite {
	private UUID id;
	private User user;
	private JobOffer jobOffer;
	private Training training;
	private SocialSupport socialSupport;
	private PsychologicalSupport psychologicalSupport;
	private FinancialSupport financialSupport;
}
