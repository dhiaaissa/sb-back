package com.inspark.sabeel.survey.infrastructure.entities;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(name = "user_answers")
public class UserAnswerEntity extends AbstractAuditingEntity {
  @Id @GeneratedValue private UUID id;

  private String answer;

  @ManyToOne
  @JoinColumn(name = "question_id")
  private QuestionEntity question;

  @ManyToOne
  @JoinColumn(name = "option_id")
  private OptionsEntity option;
}
