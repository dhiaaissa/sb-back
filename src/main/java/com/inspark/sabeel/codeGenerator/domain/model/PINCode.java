// PINCode.java
package com.inspark.sabeel.codeGenerator.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PINCode {

  private UUID id;
  private String code;
  private LocalDateTime expirationDate;
  private Boolean used;
}
