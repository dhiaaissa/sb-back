package com.inspark.sabeel.from.domain.model;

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


public class UserAnswer extends AbstractAuditingModel {
    private UUID id;
    private String answer;
    private Question question;

}
