package com.inspark.sabeel.partners.infrastructure.entity;

import com.inspark.sabeel.partners.domain.enums.resources.FinancialSupportType;
import jakarta.persistence.*;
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
@Table(name = "financial_support")
public class FinancialSupportEntity extends ResourceEntity {
    @Column(name = "type", nullable = false)
    @Enumerated(EnumType.STRING)
    private FinancialSupportType type;

    @Column(name = "description")
    private String description;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;
}
