package com.inspark.sabeel.codeGenerator.Infrastructure.Exception;

public class InvalidQRCodeFormatException extends RuntimeException {
    public InvalidQRCodeFormatException(String message) {
        super(message);
    }
}
