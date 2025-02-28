package com.inspark.sabeel.from.infrastructure.entities;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter

@Entity
public class UserAnswerEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    private String userAnswer;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private QuestionEntity question;

    @ManyToOne
    @JoinColumn(name = "answer_option_id")
    private AnswerOptionsEntity answerOption;
}
