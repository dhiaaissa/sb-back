package com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QRCodeGenerateResquestDTO {
    private int amount;
    private int month;
}
