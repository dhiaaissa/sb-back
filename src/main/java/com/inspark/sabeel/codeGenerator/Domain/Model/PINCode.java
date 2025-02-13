// PINCode.java
package com.inspark.sabeel.codeGenerator.Domain.Model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter

public class PINCode {

    private Long id;
    private Integer code;
    private LocalDateTime expirationDate;
    private boolean used;

    // Parameterless constructor for MapStruct
    public PINCode() {
    }

    // Constructor with all fields
    public PINCode(Long id, Integer code, LocalDateTime expirationDate, boolean used) {
        this.id = id;
        this.code = code;
        this.expirationDate = expirationDate;
        this.used = used;
    }

    public PINCode(Integer code, LocalDateTime localDateTime) {
        this.code = code;
        this.expirationDate = localDateTime;
    }
}