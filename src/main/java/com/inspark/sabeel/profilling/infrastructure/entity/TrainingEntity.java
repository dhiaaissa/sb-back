package com.inspark.sabeel.profilling.infrastructure.entity;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private UUID userId; // Store only the user_id


    private Boolean has_training;
    private String training_name;
    private Boolean has_desired_formation;
    private String desired_formation_name;

}
