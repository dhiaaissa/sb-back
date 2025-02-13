// QRCode.java
package com.inspark.sabeel.codeGenerator.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class QRCode extends AbstractAuditingModel {
  private UUID id;
  private PINCode pinCode;
  private LocalDateTime expirationDate;
  private String imageUrl;
  private boolean used;

  public boolean isExpired() {
    return expirationDate != null && expirationDate.isBefore(LocalDateTime.now());
  }
}
