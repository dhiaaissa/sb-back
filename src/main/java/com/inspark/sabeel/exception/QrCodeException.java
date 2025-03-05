package com.inspark.sabeel.exception;

import java.io.Serial;

public class QrCodeException extends ApplicationException {
    @Serial
    private static final long serialVersionUID = 5477619054099558741L;

    public QrCodeException(ExceptionType type) {
        super(type);
    }

    protected QrCodeException(ExceptionType type, Object[] valueParams, Object... keyParams) {
        super(type, valueParams, keyParams);
    }

    protected QrCodeException(ExceptionType type, Throwable cause, Object[] valueParams, Object... keyParams) {
        super(type, cause, valueParams, keyParams);
    }

    protected QrCodeException(ExceptionType type, Throwable cause) {
        super(type, cause);
    }

    protected QrCodeException(ExceptionType type, String message, Throwable cause, Object... keyParams) {
        super(type, message, cause, keyParams);
    }

    protected QrCodeException(ExceptionType type, Throwable cause, Object... valueParams) {
        super(type, cause, valueParams);
    }

    protected QrCodeException(ExceptionType type, String message) {
        super(type, message);
    }

    public enum QrCodeExceptionType implements ExceptionType {
        GENERIC(
                "error.server.exception.qr-code.generic.title",
                "error.server.exception.code.generic.msg",
                "Forbidden error 403"),

        QR_CODE_EXPIRED(
                "error.server.exception.qr-code-expired.title",
                "error.server.exception.qr-code-expired.msg",
                "QR Code expired : {0}"),
        QR_CODE_USED(
                "error.server.exception.qr-code-used.title",
                "error.server.exception.qr-code-used.msg",
                "QR Code used : {0}"),
        QR_CODE_GENERATION_FAILED(
                "error.server.exception.qr-generation-error.title",
                "error.server.exception.qr-generation-error.msg",
                "QR Code generation error : {0}");

        private final String messageKey;
        private final String titleKey;
        private final String messageCause;

        QrCodeExceptionType(String titleKey, String messageKey, String messageCause) {
            this.messageKey = messageKey;
            this.titleKey = titleKey;
            this.messageCause = messageCause;
        }

        @Override
        public String getTitleKey() {
            return titleKey;
        }

        @Override
        public String getMessageKey() {
            return messageKey;
        }

        @Override
        public String getMessageCause() {
            return messageCause;
        }
    }
}
