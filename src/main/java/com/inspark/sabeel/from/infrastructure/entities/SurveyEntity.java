package com.inspark.sabeel.from.infrastructure.entities;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;


@Setter
@Getter
@RequiredArgsConstructor
@Transactional
@Entity

public class SurveyEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;
    private String title;
    private String description;
    private String category;

    @OneToMany(mappedBy = "survey", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestionEntity> questions;
}
