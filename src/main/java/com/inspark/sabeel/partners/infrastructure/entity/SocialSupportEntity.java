package com.inspark.sabeel.partners.infrastructure.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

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
  @Column(name = "type", nullable = false)
  @Enumerated(EnumType.STRING)
  private SocialSupportType type;

  @Column(name = "description")
  private String description;

  @Column(name = "resource_city")
  private String resourceCity;

  @Column(name = "offered_services")
  private String offeredServices;

  @Embedded private Location location;

  @Column(name = "organizer")
  private String organizer;

  @Column(name = "date")
  private LocalDate date;

  @ManyToMany(mappedBy = "socialSupports")
  @JsonBackReference
  private List<UserEntity> user;
}
