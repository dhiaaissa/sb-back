package com.inspark.sabeel.auth.domain.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccessToken {

  protected String accessToken;
  protected String refreshToken;
}
