// QRCodeEntity.java
package com.inspark.sabeel.codeGenerator.infrastructure.entity;

import static jakarta.persistence.FetchType.LAZY;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class QRCodeEntity extends AbstractAuditingEntity {

  @Id @GeneratedValue private UUID id;

  @OneToOne(fetch = LAZY)
  @JoinColumn(name = "pin_code_id", referencedColumnName = "id", nullable = false)
  private PINCodeEntity pinCode;

  private LocalDateTime expirationDate;

  private String imageUrl;
}
