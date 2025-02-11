package com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response;

import java.time.LocalDateTime;


public record QRCodeDTOResponse(
        Long id,
        LocalDateTime expirationDate,
        String imageUrl,
        PINCodeDTOResponse pinCode
) {


}