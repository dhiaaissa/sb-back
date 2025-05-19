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
@MappedSuperclass
public class ResourceEntity extends AbstractAuditingEntity {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "link")
    private String link;

    @ManyToOne
    private PartnerEntity partner;

	@Column(nullable = false)
	private Boolean isFavorite;

	@Column(name="score")
	private Integer score;

}
