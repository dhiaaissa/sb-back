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

import java.util.UUID;

@Setter
@Getter
@RequiredArgsConstructor
@Transactional


@Entity
public class TrainingEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "has_training")
    private Boolean hasTraining;

    @Column(name = "training_name")
    private String trainingName;

    @Column(name = "has_desired_training")
    private Boolean hasDesiredTraining;

    @Column(name = "desired_training_name")
    private String desiredTrainingName;
}
