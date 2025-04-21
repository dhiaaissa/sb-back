package com.inspark.sabeel.survey.domain.model;

import com.inspark.sabeel.partners.domain.enums.StressLevel;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.users.domain.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
public class PsychologicalState extends AbstractAuditingModel {
    private double score;
    private StressLevel stressLevel;
    private int totalScore;
    private int maxPossibleScore;
    private User user;
}
