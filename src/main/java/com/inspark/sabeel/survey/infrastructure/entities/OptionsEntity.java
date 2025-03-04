package com.inspark.sabeel.survey.infrastructure.entities;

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

}
