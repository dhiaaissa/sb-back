package com.inspark.sabeel.profilling.infrastructure.entity;

import com.inspark.sabeel.profilling.domain.enums.TypeOfEducation;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.transaction.annotation.Transactional;

@Setter
@Getter
@RequiredArgsConstructor
@Transactional
@Entity
@SuperBuilder
@Table(name = "user_educations")
public class EducationEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "level_of_education")
    private String levelOfEducation;

    @Column(name = "type_of_education")
    @Enumerated(EnumType.STRING)
    private TypeOfEducation typeOfEducation;
}
