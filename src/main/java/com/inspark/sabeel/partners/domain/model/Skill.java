package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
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
public class Skill extends AbstractAuditingModel {
    private UUID id;
    private String name;

    private int profileUsageCount;

    private double popularityScore;
}
