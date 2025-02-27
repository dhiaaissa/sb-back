package com.inspark.sabeel.from.domain.model;

import com.inspark.sabeel.from.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor

public class Answer extends AbstractAuditingModel {
    private UUID id;
    private String value;
    private String userValue;
    private Integer answerOrder;
    private QuestionEntity question;


}
