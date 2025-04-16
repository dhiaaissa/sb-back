package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.PartnerCategory;
import com.inspark.sabeel.partners.domain.enums.PartnerType;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.shared.entity.Location;
import java.util.List;
import java.util.UUID;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Partner extends AbstractAuditingModel {
    private UUID id;
    private List<JobOffer> jobOffers;
    private List<Training> trainings;
    private String name;
    private Location location;
    private String partnerCity;
    private String contactName;
    private String contactOccupation;
    private String contactPhone;
    private String contactEmail;
    private PartnerCategory category;
    private PartnerType type;
    private String field;
    private String geographicCoverage;
    private List<String> supportTypes;
    private String equalOpportunityPolicy;
    private String plansToHireNextYear;
    private String logo;
    private Boolean isUser;
    private Long ressourcesCount;
    private Long opportunitiesCount;
}
