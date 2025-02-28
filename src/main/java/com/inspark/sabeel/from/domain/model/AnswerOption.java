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

public class AnswerOption extends AbstractAuditingModel {
    private UUID id;
    private String value;
    private Integer optionOrder;
    private QuestionEntity question;


}
