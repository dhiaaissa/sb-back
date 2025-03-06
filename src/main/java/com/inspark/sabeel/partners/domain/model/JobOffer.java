package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.DiplomaType;
import com.inspark.sabeel.partners.domain.enums.EmploymentType;
import com.inspark.sabeel.partners.domain.enums.JobOfferType;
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
public class JobOffer extends Opportunity {

    private EmploymentType employmentType;
    private JobOfferType jobOfferType;
    private DiplomaType requiredDiploma;
}
