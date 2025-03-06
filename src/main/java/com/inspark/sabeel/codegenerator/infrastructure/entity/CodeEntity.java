package com.inspark.sabeel.codegenerator.infrastructure.entity;

import com.inspark.sabeel.codegenerator.domain.enums.PinCodeStatus;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "codes")
public class CodeEntity extends AbstractAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "code", nullable = false, unique = true)
    private String code;

    private LocalDateTime expirationDate;

    private UUID userId;

    @Column(name = "validity_period_in_months")
    private Integer validityPeriodInMonths;

    @Column
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private PinCodeStatus status;

    @Column(name = "activated_at")
    private LocalDateTime activatedAt;
}
