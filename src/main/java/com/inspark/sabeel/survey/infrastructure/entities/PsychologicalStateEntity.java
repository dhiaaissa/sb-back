package com.inspark.sabeel.survey.infrastructure.entities;

import com.inspark.sabeel.partners.domain.enums.StressLevel;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@Table(name = "psychological_state")
public class PsychologicalStateEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    private double score;

    @Enumerated(EnumType.STRING)
    private StressLevel stressLevel;

    private int totalScore;
    private int maxPossibleScore;

    @ManyToOne
    private UserEntity user;
}
