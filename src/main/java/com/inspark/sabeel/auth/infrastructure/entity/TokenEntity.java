package com.inspark.sabeel.auth.infrastructure.entity;

import static jakarta.persistence.EnumType.STRING;
import static jakarta.persistence.GenerationType.IDENTITY;

import com.inspark.sabeel.auth.domain.enums.TokenType;
import jakarta.persistence.*;
import java.util.UUID;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
    name = "tokens",
    indexes = {
      @Index(name = "idx_token_on_tokens", columnList = "token"),
      @Index(name = "idx_user_id_on_tokens", columnList = "userId")
    })
public class TokenEntity {

  @Id
  @GeneratedValue(strategy = IDENTITY)
  private Long id;

  @Column(unique = true, length = 500)
  private String token;

  @Enumerated(STRING)
  private TokenType tokenType;

  private boolean used;
  private UUID userId;
}
