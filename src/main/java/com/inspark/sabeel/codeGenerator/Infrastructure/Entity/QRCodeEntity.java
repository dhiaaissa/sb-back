// QRCodeEntity.java
package com.inspark.sabeel.codeGenerator.Infrastructure.Entity;

import com.inspark.sabeel.shared.AbstractAuditingEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class QRCodeEntity extends AbstractAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pin_code_id", referencedColumnName = "id", nullable = false)
    private PINCodeEntity pinCode;

    private LocalDateTime expirationDate;

    private String imageUrl;

}