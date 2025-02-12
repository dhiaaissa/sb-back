package com.inspark.sabeel.codeGenerator.Infrastructure.Exception;

public class QRCodeNotFoundException extends RuntimeException {
    public QRCodeNotFoundException(String message) {
        super(message);
    }
}
