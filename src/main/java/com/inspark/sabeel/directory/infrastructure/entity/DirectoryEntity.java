package com.inspark.sabeel.directory.infrastructure.entity;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.shared.entity.Location;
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
@Table(name = "directories")
public class DirectoryEntity extends AbstractAuditingEntity {

    @GeneratedValue
    @Id
    private UUID id;

    @Column(name = "type", nullable = false)
    @Enumerated(EnumType.STRING)
    private DirectoryType type;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "location")
    @Embedded
    private Location location;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "directory_city")
    private String directoryCity;
}
