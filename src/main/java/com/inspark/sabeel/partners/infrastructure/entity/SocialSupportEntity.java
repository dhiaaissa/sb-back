package com.inspark.sabeel.partners.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(name = "social_support")
public class SocialSupportEntity extends ResourceEntity {
  @Column(name = "city")
  private String city;

  @Column(name = "offered_services")
  private String offeredServices;

  @Column(name = "target")
  private String target;

  @Column(name = "access_mode")
  private String accessMode;

  @Column(name = "link")
  private String link;
}
