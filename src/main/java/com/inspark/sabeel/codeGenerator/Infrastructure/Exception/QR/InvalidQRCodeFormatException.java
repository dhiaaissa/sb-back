package com.inspark.sabeel.codeGenerator.Infrastructure.Exception.QR;

public class InvalidQRCodeFormatException extends RuntimeException {
    public InvalidQRCodeFormatException(String message) {
        super(message);
    }
}
