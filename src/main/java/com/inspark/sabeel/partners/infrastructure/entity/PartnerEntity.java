package com.inspark.sabeel.partners.infrastructure.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.inspark.sabeel.partners.domain.enums.PartnerCategory;
import com.inspark.sabeel.partners.domain.enums.PartnerType;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.shared.entity.Location;
import jakarta.persistence.*;
import java.util.List;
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
@Entity
@Table(name = "partners")
public class PartnerEntity extends AbstractAuditingEntity {
  @Id private UUID id;

  @OneToMany(mappedBy = "partner", cascade = CascadeType.ALL)
  @JsonManagedReference("partner-opportunities")
  private List<JobOfferEntity> jobOffers;

  @OneToMany(mappedBy = "partner", cascade = CascadeType.ALL)
  @JsonManagedReference("partner-opportunities")
  private List<TrainingEntity> trainings;

  @OneToMany(mappedBy = "partner", cascade = CascadeType.ALL)
  @JsonIgnore
  private List<FinancialSupportEntity> financialSupports;

  @OneToMany(mappedBy = "partner", cascade = CascadeType.ALL)
  @JsonIgnore
  private List<SocialSupportEntity> socialSupports;

  @OneToMany(mappedBy = "partner", cascade = CascadeType.ALL)
  @JsonIgnore
  private List<PsychologicalSupportEntity> psychologicalSupports;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "partner_city")
  private String partnerCity;

  @Column(name = "location")
  @Embedded
  private Location location;

  @Column(name = "contact_name", nullable = false)
  private String contactName;

  @Column(name = "contact_occupation", nullable = false)
  private String contactOccupation;

  @Column(name = "contact_phone", nullable = false)
  private String contactPhone;

  @Column(name = "contact_email", nullable = false)
  private String contactEmail;

  @Column(name = "category", nullable = false)
  @Enumerated(EnumType.STRING)
  private PartnerCategory category;

  @Column(name = "type", nullable = false)
  @Enumerated(EnumType.STRING)
  private PartnerType type;

  @Column(name = "field", nullable = false)
  private String field;

  @Column(name = "geographic_coverage", nullable = false)
  private String geographicCoverage;

  @ElementCollection(targetClass = String.class, fetch = FetchType.EAGER)
  @CollectionTable(name = "partner_support_types", joinColumns = @JoinColumn(name = "partner_id"))
  @Column(name = "support_type", nullable = false)
  private List<String> supportTypes;

  @Column(name = "equal_opportunity_policy", nullable = false)
  private String equalOpportunityPolicy;

  @Column(name = "plans_to_hire_next_year", nullable = false)
  private String plansToHireNextYear;

  @Column(name = "logo")
  private String logo;

  @Column(name = "is_user")
  private Boolean isUser;
}
