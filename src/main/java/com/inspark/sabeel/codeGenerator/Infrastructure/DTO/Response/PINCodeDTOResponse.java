package com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class PINCodeDTOResponse {

    private Long id;
    private Integer code;
    private LocalDateTime expirationDate;
    private boolean used;

    public PINCodeDTOResponse(Long id, Integer code, LocalDateTime expirationDate, boolean used) {
        this.id = id;
        this.code = code;
        this.expirationDate = expirationDate;
        this.used = used;
    }
}