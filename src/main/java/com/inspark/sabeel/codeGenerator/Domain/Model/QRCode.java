// QRCode.java
package com.inspark.sabeel.codeGenerator.Domain.Model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class QRCode extends AbstractAuditingModel {
    private UUID id;
    private PINCode pinCode;
    private LocalDateTime expirationDate;
    private String imageUrl; // File path of the saved image
    private boolean used;

    public boolean isExpired() {
        return expirationDate != null && expirationDate.isBefore(LocalDateTime.now());
    }

}