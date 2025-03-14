package com.inspark.sabeel.profilling.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@RequiredArgsConstructor
@Getter
@Setter
public class UserTraining extends AbstractAuditingModel {

    private UUID id;
    private UUID userId;

    private Boolean hasTraining;
    private String trainingName;
    private String obtainedTrainingLevel;
    private Boolean hasDesiredTraining;
    private String desiredTrainingName;
}
