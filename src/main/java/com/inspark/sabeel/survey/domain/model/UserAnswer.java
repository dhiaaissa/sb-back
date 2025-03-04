package com.inspark.sabeel.survey.domain.model;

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
public class UserAnswer extends AbstractAuditingModel {

    private UUID id;
    private UUID userId;
    private UUID surveyId;
    private UUID questionId;
    private List<Option> options;

}