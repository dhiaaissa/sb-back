package com.inspark.sabeel.partners.infrastructure.entity;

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

    @Column(name = "city", nullable = false)
    private String city;

    @Column(name = "target")
    private String target;

    @Column(name = "responsible")
    private String responsible;

    @Column(name = "address")
    private String address;
}
