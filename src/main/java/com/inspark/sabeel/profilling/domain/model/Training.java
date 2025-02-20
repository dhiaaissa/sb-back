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
    private UUID userId; // Store only the user_id

    private Boolean has_training;
    private String training_name;
    private Boolean has_desired_training;
    private String desired_training_name;
}
