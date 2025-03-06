package com.inspark.sabeel.partners.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class SocialSupport extends Resource {
  private String city;
  private String offeredServices;
  private String target;
  private String accessMode;
  private String link;
}
