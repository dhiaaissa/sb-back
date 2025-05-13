package com.inspark.sabeel.partners.infrastructure.entity;

import static jakarta.persistence.EnumType.STRING;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.inspark.sabeel.partners.domain.enums.*;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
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
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Table(name = "opportunities")
public class OpportunityEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;
	@JsonBackReference
    @ManyToOne
    @JoinColumn(name = "partner_id")
    private PartnerEntity partner;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "domain", nullable = false)
    private String domain;

    @Embedded
    private Location location;

    private Integer score;

    @Enumerated(STRING)
    @Column(nullable = false)
    private OpportunityType type;

    //  @ManyToOne
    //  @JoinColumn(name = "partner_id", nullable = false)
    //  private PartnerEntity partner;

    @Enumerated(STRING)
    @Column(nullable = false)
    private AudienceType targetAudience;

	@Column(nullable = false)
	private Boolean isFavorite;



}
