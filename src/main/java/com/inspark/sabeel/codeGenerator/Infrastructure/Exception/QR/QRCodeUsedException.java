package com.inspark.sabeel.codeGenerator.Infrastructure.Exception;

public class QRCodeUsedException extends RuntimeException {
    public QRCodeUsedException(String message) {
        super(message);
    }
}
