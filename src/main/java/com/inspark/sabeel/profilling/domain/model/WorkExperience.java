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
    private UUID userId; // Store only the user_id

    private Boolean has_work_experience;
    private String work_category;

    private LocalDateTime start_year;
    private LocalDateTime end_year;

    private Boolean has_related_work_training;
    private String related_work_training;
}
