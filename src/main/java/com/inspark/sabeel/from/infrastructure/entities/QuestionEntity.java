package com.inspark.sabeel.from.infrastructure.entities;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
@Entity
@RequiredArgsConstructor
public class QuestionEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;
    private String value;
    private Integer questionOrder;
    private String questionType;

    @ManyToOne
    @JoinColumn(name = "survey_id")
    private SurveyEntity survey;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnswerOptionsEntity> answerOptions;
}
