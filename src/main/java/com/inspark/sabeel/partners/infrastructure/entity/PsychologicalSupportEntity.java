package com.inspark.sabeel.partners.infrastructure.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.inspark.sabeel.partners.domain.enums.PsychologicalSupportTag;
import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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
@Table(name = "psychological_support")
public class PsychologicalSupportEntity extends ResourceEntity {

  @Column(name = "resource_city", nullable = false)
  private String resourceCity;

  @Column(name = "target")
  private String target;

  @Column(name = "responsible")
  private String responsible;

  @Column(name = "date")
  private LocalDate date;

  @Column(name = "duration")
  private int duration;

  @Embedded private Location location;

  @ElementCollection(fetch = FetchType.EAGER)
  @CollectionTable(
      name = "psychological_support_tags",
      joinColumns = @JoinColumn(name = "support_id"))
  @Column(name = "tag")
  @Enumerated(EnumType.STRING)
  private Set<PsychologicalSupportTag> tags = new HashSet<>();

  @ManyToMany(mappedBy = "psychologicalSupports")
  @JsonBackReference
  private List<UserEntity> user;
}
