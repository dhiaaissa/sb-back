package com.inspark.sabeel.codegenerator.domain.model;

import com.inspark.sabeel.codegenerator.domain.enums.PinCodeStatus;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Code extends AbstractAuditingModel {

    @Id
    @GeneratedValue
    private UUID id;

    private String code;
    private LocalDateTime expirationDate;
    private Short validityPeriodInMonths;
    private UUID userId;
    private String imageUrl;
    private LocalDateTime activatedAt;

    @Enumerated(EnumType.STRING)
    private PinCodeStatus status;
}
