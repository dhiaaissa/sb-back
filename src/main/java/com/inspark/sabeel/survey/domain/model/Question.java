package com.inspark.sabeel.survey.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.survey.domain.enums.QuestionType;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
public class Question extends AbstractAuditingModel {
    private UUID id;
    private String value;
    private Integer order;
    private QuestionType type;
    private Survey survey;
    private List<Option> options;
}
