package com.inspark.sabeel.codeGenerator.Infrastructure.DTO.Response;

import java.time.LocalDateTime;
import java.util.UUID;


public record QRCodeDTOResponse(
        UUID id,
        LocalDateTime expirationDate,
        String imageUrl,
        PINCodeDTOResponse pinCode
) {


}