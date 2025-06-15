package com.inspark.sabeel.partners.infrastructure.entity;

import static jakarta.persistence.EnumType.STRING;

import com.inspark.sabeel.partners.domain.enums.DiplomaType;
import com.inspark.sabeel.partners.domain.enums.EmploymentType;
import com.inspark.sabeel.partners.domain.enums.JobOfferType;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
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
@Table(name = "job_offers")
public class JobOfferEntity extends OpportunityEntity {
    @Enumerated(STRING)
    @Column(name = "employment_type", nullable = false)
    private EmploymentType employmentType;

    @Enumerated(STRING)
    private JobOfferType jobOfferType;

    @Enumerated(STRING)
    @Column(name = "required_diploma", nullable = false)
    private DiplomaType requiredDiploma;


}
