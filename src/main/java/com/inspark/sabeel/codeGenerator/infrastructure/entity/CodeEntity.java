package com.inspark.sabeel.codeGenerator.infrastructure.entity;

import com.inspark.sabeel.codeGenerator.domain.enums.PinCodeStatus;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "code_entity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class CodeEntity extends AbstractAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String code;

    private LocalDateTime expirationDate;

    @Column(nullable = false)
    private Integer duration;

    @Column
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "pincodestatus")
    private PinCodeStatus pinCodeStatus;
}