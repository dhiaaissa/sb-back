package com.inspark.sabeel.codeGenerator.Domain.Port.Input;

import com.inspark.sabeel.codeGenerator.Domain.Model.QRCode;


public interface QRCodeUseCase {
    QRCode createQRCode();

    QRCode getQRCodeById(Long id);

    QRCode verifyQRCode(Long qrCodeId);
}