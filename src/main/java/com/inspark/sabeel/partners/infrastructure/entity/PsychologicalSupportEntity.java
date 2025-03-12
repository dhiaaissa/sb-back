package com.inspark.sabeel.partners.infrastructure.entity;

import com.inspark.sabeel.partners.domain.enums.resources.PsychologicalSupportType;
import jakarta.persistence.*;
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
    @Column(name = "type", nullable = false)
    @Enumerated(EnumType.STRING)
    private PsychologicalSupportType type;

    @Column(name = "city", nullable = false)
    private String city;

    // If the type is "Directory", the following fields are required
    @Column(name = "offered_services")
    private String offeredServices;

    @Column(name = "target")
    private String target;

    @Column(name = "access_mode")
    private String accessMode;

    // otherwise, the following fields are required
    @Column(name = "tracking_type")
    private String trackingType;

    @Column(name = "duration")
    private String duration;

    @Column(name = "responsible")
    private String responsible;
}
