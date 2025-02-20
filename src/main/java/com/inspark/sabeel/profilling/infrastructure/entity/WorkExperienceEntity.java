package com.inspark.sabeel.profilling.infrastructure.entity;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@RequiredArgsConstructor

@Transactional
@Entity
public class WorkExperienceEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "has_work_experience")
    private Boolean hasWorkExperience;

    @Column(name = "work_category")
    private String workCategory;

    @Column(name = "start_year")
    private LocalDateTime startYear;

    @Column(name = "end_year")
    private LocalDateTime endYear;

    @Column(name = "has_related_work_training")
    private Boolean hasRelatedWorkTraining;

    @Column(name = "related_work_training")
    private String relatedWorkTraining;
}
