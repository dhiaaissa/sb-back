package com.inspark.sabeel.auth.domain.model;

import com.inspark.sabeel.auth.domain.enums.RoleType;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Role {
  private Integer id;
  private RoleType name;
}
