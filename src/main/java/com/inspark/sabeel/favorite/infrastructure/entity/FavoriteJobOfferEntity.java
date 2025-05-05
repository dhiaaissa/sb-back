package com.inspark.sabeel.favorite.infrastructure.entity;


import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(uniqueConstraints = {
	@UniqueConstraint(columnNames = {"user_id", "job_offer_id"})
})
public class FavoriteJobOfferEntity {
	@Id
	@GeneratedValue
	private UUID id;

	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private UserEntity user;

	@ManyToOne
	@JoinColumn(name = "job_offer_id", nullable = false)
	private JobOfferEntity jobOffer;

	@ManyToOne
	@JoinColumn(name = "training_id", nullable = true)
	private TrainingEntity training;

}
