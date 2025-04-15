package com.inspark.sabeel.survey.infrastructure.entities;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.survey.domain.enums.QuestionType;
import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(name = "survey_questions")
public class QuestionEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    private String value;

    @Column(name = "question_order")
    private Integer order;

    @Column(name = "question_type")
    @Enumerated(EnumType.STRING)
    private QuestionType type;

    @ManyToOne
    @JoinColumn(name = "survey_id")
    private SurveyEntity survey;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OptionsEntity> options;
}
