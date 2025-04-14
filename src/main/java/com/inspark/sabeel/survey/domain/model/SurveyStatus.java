package com.inspark.sabeel.survey.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.survey.domain.enums.SurveyStatusType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
public class SurveyStatus extends AbstractAuditingModel {
    private SurveyStatusType status;
    private Survey survey;
}
