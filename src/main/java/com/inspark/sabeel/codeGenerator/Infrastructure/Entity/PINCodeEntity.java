// PINCodeEntity.java
package com.inspark.sabeel.codeGenerator.Infrastructure.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
public class PINCodeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    private Integer code;

    private LocalDateTime expirationDate;

    private boolean used;


    public PINCodeEntity() {
    }

    public PINCodeEntity(Integer code, LocalDateTime expirationDate, boolean used) {
        this.code = code;
        this.expirationDate = expirationDate;
        this.used = used;
    }
}