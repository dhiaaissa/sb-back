package com.inspark.sabeel.auth.infrastructure.entity;

import com.inspark.sabeel.auth.domain.enums.CodeStatus;
import com.inspark.sabeel.auth.domain.enums.CodeType;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(
    name = "codes",
    indexes = {@Index(name = "idx_user_id_on_codes", columnList = "userId")})
public class CodeEntity extends AbstractAuditingEntity {

  @Id @GeneratedValue private UUID id;

  @Column(name = "code", nullable = false)
  private String code;

  @Column(name = "expiredAt", nullable = false)
  private Instant expireAt;

  @Column(name = "type", nullable = false)
  @Enumerated(EnumType.STRING)
  private CodeType type;

  @Column(name = "status", nullable = false)
  @Enumerated(EnumType.STRING)
  private CodeStatus status;

  @Column(name = "userId")
  private UUID userId;

  @Column(name = "email")
  private String email;
}
