package com.inspark.sabeel.partners.infrastructure.entity;

import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import jakarta.persistence.*;
import java.time.LocalDate;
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

    @Column(name = "city")
    private String city;

    @Column(name = "offered_services")
    private String offeredServices;

    @Column(name = "address")
    private String address;

    @Column(name = "organizer")
    private String organizer;

    @Column(name = "link")
    private String link;

    @Column(name = "date")
    private LocalDate date;
}
