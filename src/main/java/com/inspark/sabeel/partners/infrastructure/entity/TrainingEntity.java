package com.inspark.sabeel.partners.infrastructure.entity;

import static jakarta.persistence.EnumType.STRING;

import com.inspark.sabeel.partners.domain.enums.TrainingCost;
import com.inspark.sabeel.partners.domain.enums.TrainingRequirement;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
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
@Entity
@Table(name = "trainings")
public class TrainingEntity extends OpportunityEntity {

    @Enumerated(STRING)
    @Column(name = "requirement", nullable = false)
    private TrainingRequirement requirement;

    @Enumerated(STRING)
    @Column(name = "cost", nullable = false)
    private TrainingCost cost;

    @Column(name = "village_name")
    private String villageName;

    @Column(nullable = false, name = "start_date")
    private LocalDate startDate;

    @Column(nullable = false, name = "duration_in_days")
    private Integer durationInDays;

}
