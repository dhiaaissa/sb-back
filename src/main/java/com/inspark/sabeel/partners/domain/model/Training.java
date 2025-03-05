package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.TrainingCost;
import com.inspark.sabeel.partners.domain.enums.TrainingRequirement;
import java.time.LocalDate;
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
public class Training extends Opportunity {

    private TrainingRequirement requirement;
    private TrainingCost cost;
    private String villageName;
    private LocalDate startDate;
    private Integer durationInDays;
}
