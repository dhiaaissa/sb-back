package com.inspark.sabeel.codeGenerator.Infrastructure.Exception.QR;

public class QRCodeNotFoundException extends RuntimeException {
    public QRCodeNotFoundException(String message) {
        super(message);
    }
}
