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
public class Education extends AbstractAuditingModel {

    private UUID id;
    private UUID userId; // Store only the user_id

    private String level_of_education;
    private String type_of_education;
}
