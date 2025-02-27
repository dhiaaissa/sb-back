package com.inspark.sabeel.from.infrastructure.entities;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
@Entity
@RequiredArgsConstructor
public class AnswerEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;
    private String value;
    private String userValue;
    private Integer answerOrder;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private QuestionEntity question;
}