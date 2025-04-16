package com.inspark.sabeel.survey.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.survey.domain.enums.SurveyCategory;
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
public class Survey extends AbstractAuditingModel {
    private UUID id;
    private String title;
    private String description;
    private SurveyCategory category;
    private List<Question> questions;
}
