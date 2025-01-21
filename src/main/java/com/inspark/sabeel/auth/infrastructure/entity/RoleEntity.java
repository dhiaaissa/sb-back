package com.inspark.sabeel.auth.infrastructure.entity;

import com.inspark.sabeel.auth.domain.enums.RoleType;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "roles")
public class RoleEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(name = "name", nullable = false, unique = true)
  @Enumerated(EnumType.STRING)
  private RoleType name;
}
