package com.inspark.sabeel.profilling.infrastructure.entity;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Setter
@Getter
@RequiredArgsConstructor
@Transactional
@Entity
@SuperBuilder
public class EducationEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "level_of_education")
    private String levelOfEducation;

    @Column(name = "type_of_education")
    private String typeOfEducation;
}
