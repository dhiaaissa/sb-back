package com.inspark.sabeel.profilling.infrastructure.entity;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.transaction.annotation.Transactional;

@Setter
@Getter
@RequiredArgsConstructor
@Transactional
@Entity
@Table(name = "user_trainings")
public class UserTrainingEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "has_training")
    private Boolean hasTraining;

    @Column(name = "training_name")
    private String trainingName;

    @Column(name = "obtained_training_level")
    private String obtainedTrainingLevel;

    @Column(name = "has_desired_training")
    private Boolean hasDesiredTraining;

    @Column(name = "desired_training_name")
    private String desiredTrainingName;
}
