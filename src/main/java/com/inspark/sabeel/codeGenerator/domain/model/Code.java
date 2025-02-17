package com.inspark.sabeel.codeGenerator.domain.model;

import com.inspark.sabeel.codeGenerator.domain.enums.PinCodeStatus;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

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
    private Integer duration;
    private String imageUrl;
    @Enumerated(EnumType.STRING)
    private PinCodeStatus pinCodeStatus;
}