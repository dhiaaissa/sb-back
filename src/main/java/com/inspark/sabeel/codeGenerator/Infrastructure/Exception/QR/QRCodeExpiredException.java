package com.inspark.sabeel.codeGenerator.Infrastructure.Exception.QR;

public class QRCodeExpiredException extends RuntimeException {
    public QRCodeExpiredException(String message) {
        super(message);
    }
}
