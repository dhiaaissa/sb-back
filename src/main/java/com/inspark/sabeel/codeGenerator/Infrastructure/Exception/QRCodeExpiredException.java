package com.inspark.sabeel.codeGenerator.Infrastructure.Exception;

public class QRCodeExpiredException extends RuntimeException {
    public QRCodeExpiredException(String message) {
        super(message);
    }
}
