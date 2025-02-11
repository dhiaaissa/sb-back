// PINCode.java
package com.inspark.sabeel.codeGenerator.Domain.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PINCode {

    private UUID id;
    private Integer code;
    private LocalDateTime expirationDate;
    private boolean used;


    public PINCode(Integer code, LocalDateTime localDateTime) {
        this.code = code;
        this.expirationDate = localDateTime;
        this.used = false;
    }
}