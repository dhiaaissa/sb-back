package com.inspark.sabeel.auth.domain.model;

import com.inspark.sabeel.auth.domain.enums.CodeStatus;
import com.inspark.sabeel.auth.domain.enums.CodeType;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import java.time.Instant;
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
public class AuthCode extends AbstractAuditingModel {

  private UUID id;
  private String code;
  private CodeType type;
  private Instant expireAt;
  private CodeStatus status;
  private UUID userId;
  private String email;
}
