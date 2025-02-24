package com.inspark.sabeel.profilling.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@SuperBuilder
@RequiredArgsConstructor
@Getter
@Setter
public class Training extends AbstractAuditingModel {

    private UUID id;
    private UUID userId;

    private Boolean hasTraining;
    private String trainingName;
    private Boolean hasDesiredTraining;
    private String desiredTrainingName;
}
