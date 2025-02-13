package com.inspark.sabeel.codeGenerator.Domain.Port.Input;

import com.inspark.sabeel.codeGenerator.Domain.Model.QRCode;

import java.util.List;


public interface QRCodeUseCase {
    QRCode createQRCode(int amount);

    QRCode getQRCodeById(Long id);

    List<QRCode> createAmountOfQRCode(int amount, int months);

    QRCode verifyQRCode(Long qrCodeId);

    List<QRCode> getAllQRCode();

}