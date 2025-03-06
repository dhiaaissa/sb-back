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
public class UserConstraint extends AbstractAuditingModel {
    private UUID id;
    private UUID userId;

    private String constraintsType;
    private String availabilityType;
}
