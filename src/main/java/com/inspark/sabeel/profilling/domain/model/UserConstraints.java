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
public class UserConstraints extends AbstractAuditingModel {
    private UUID id;
    private UUID userId;

    private String constraintsType;
    private String availabilityType;
}
