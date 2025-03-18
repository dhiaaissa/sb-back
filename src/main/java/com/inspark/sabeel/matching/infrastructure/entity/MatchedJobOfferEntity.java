package com.inspark.sabeel.matching.infrastructure.entity;

import com.inspark.sabeel.matching.domain.enums.DistanceCategory;
import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(
        name = "matched_job_offers",
        indexes = {
            @Index(name = "idx_user_id", columnList = "user_id"),
            @Index(name = "idx_job_offer_id", columnList = "job_offer_id")
        })
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatchedJobOfferEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_offer_id", nullable = false)
    private JobOfferEntity jobOffer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "distance_in_meters")
    private double distanceInMeters;

    @Column(name = "distance_in_km")
    private double distanceInKm;

    @Column(name = "exact_match")
    private boolean exactMatch;

    @Column(name = "matching_score")
    private double matchingScore;

    @ElementCollection
    @CollectionTable(name = "matched_criteria", joinColumns = @JoinColumn(name = "matched_job_offer_id"))
    @Column(name = "criteria")
    private List<String> matchingCriteria;

    @ElementCollection
    @CollectionTable(name = "missing_user_data", joinColumns = @JoinColumn(name = "matched_job_offer_id"))
    @Column(name = "missing_data")
    private List<String> missingUserData;

    @Column(name = "estimated_travel_time_by_car_in_minutes")
    private double estimatedTravelTimeByCarInMinutes;

    @Column(name = "estimated_travel_time_by_bike_in_minutes")
    private double estimatedTravelTimeByBikeInMinutes;

    @Column(name = "estimated_travel_time_by_foot_in_minutes")
    private double estimatedTravelTimeByFootInMinutes;

    @Enumerated(EnumType.STRING)
    @Column(name = "distance_category")
    private DistanceCategory distanceCategory;

    @Column(name = "days_since_posted")
    private long daysSincePosted;

    @CreatedDate
    @Column(name = "matched_at")
    private Instant matchedAt;
}
