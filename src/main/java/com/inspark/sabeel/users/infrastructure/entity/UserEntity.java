package com.inspark.sabeel.users.infrastructure.entity;

import com.inspark.sabeel.favorite.infrastructure.entity.FavoriteEntity;
import com.inspark.sabeel.gamification.infra.entities.PointsEntity;
import com.inspark.sabeel.partners.infrastructure.entity.SkillEntity;
import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.MaritalState;
import jakarta.persistence.*;
import java.time.LocalDate;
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
@Table(name = "users")
public class UserEntity extends BaseUserEntity {

  @Column(name = "secondary_phone_number")
  private String secondaryPhoneNumber;

  @Column(name = "date_of_birth")
  private LocalDate dateOfBirth;

  @Embedded private Location location;

  @Enumerated(EnumType.STRING)
  @Column(name = "gender")
  private Gender gender;

  @Enumerated(EnumType.STRING)
  @Column(name = "marital_status")
  private MaritalState maritalStatus;

  @Column(name = "village_name")
  private String villageName;

  @ManyToMany
  @JoinTable(
      name = "user_skills",
      joinColumns = @JoinColumn(name = "user_id"),
      inverseJoinColumns = @JoinColumn(name = "skill_id"))
  private Set<SkillEntity> skills;

  @OneToOne(cascade = CascadeType.ALL)
  @JoinColumn(name = "gamification_points_id", referencedColumnName = "id")
  private PointsEntity gamificationPoints;

  @OneToMany(mappedBy = "users")
  private Set<FavoriteEntity> favorites;
}
