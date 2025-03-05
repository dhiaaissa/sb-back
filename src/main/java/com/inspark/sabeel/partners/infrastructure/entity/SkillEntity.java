package com.inspark.sabeel.partners.infrastructure.entity;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import java.util.UUID;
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
@Table(name = "skills")
public class SkillEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "profile_usage_count", nullable = false)
    private int profileUsageCount;

    @Column(name = "popularity_score")
    private double popularityScore;

    public double calculatePopularityScore(int profileUsageCount) {
        return profileUsageCount * 0.1;
    }
}
