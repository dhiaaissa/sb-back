package com.inspark.sabeel.survey.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
public class UserAnswer extends AbstractAuditingModel {
  private UUID id;
  private String answer;
  private Question question;
}
