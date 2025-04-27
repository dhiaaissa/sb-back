package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.AudienceType;
import com.inspark.sabeel.partners.domain.enums.OpportunityType;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.shared.entity.Location;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Opportunity extends AbstractAuditingModel {

    private UUID id;
    private String title;
    private String description;
    private String domain;
    private OpportunityType type;
    private Partner partner;
    private Integer score;
    private Location location;
    private AudienceType targetAudience;
	private Boolean isFavorite ;

	public void selectFavorite() {
		this.isFavorite = !this.isFavorite;
	}
}
