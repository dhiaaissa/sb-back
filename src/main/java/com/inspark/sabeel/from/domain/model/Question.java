package com.inspark.sabeel.from.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;


@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor


public class Question extends AbstractAuditingModel {
    private UUID id;
    private String value;
    private Integer questionOrder;
    private String questionType;
    private Survey survey;
    private List<AnswerOption> answerOptions;

  
}
