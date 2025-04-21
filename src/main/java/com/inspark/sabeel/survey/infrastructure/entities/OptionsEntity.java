package com.inspark.sabeel.survey.infrastructure.entities;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Entity
@RequiredArgsConstructor
@Table(name = "question_options")
public class OptionsEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    private String value;

    @Column(name = "option_order")
    private Integer order;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private QuestionEntity question;

    @Column(name = "option_score")
    private Integer score;

    @OneToMany(mappedBy = "option", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserAnswerEntity> userAnswers;
}
