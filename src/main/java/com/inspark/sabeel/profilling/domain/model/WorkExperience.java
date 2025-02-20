package com.inspark.sabeel.profilling.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@SuperBuilder
@RequiredArgsConstructor
@Getter
@Setter
public class WorkExperience extends AbstractAuditingModel {

    private UUID id;
    private UUID userId;

    private Boolean hasWorkExperience;
    private String workCategory;

    private LocalDateTime startYear;
    private LocalDateTime endYear;

    private Boolean hasRelatedWorkTraining;
    private String relatedWorkTraining;
}
