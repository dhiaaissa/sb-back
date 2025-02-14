// PINCodeEntity.java
package com.inspark.sabeel.codeGenerator.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PINCodeEntity {

  @Id @GeneratedValue private UUID id;
  private String code;
  private LocalDateTime expirationDate;
  private Boolean used;
}
