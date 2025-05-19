package com.inspark.sabeel.exception;

public class UnexpectedException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public enum UnexpectedExceptionType implements ExceptionType {
        GENERIC("error.server.unexpected.generic.title", "error.server.unexpected.generic.msg", null),
        SYSTEM_ERROR(
                "error.server.unexpected.system-error.title",
                "error.server.unexpected.system-error.msg",
                "error.server.unexpected.system-error.cause"),
        DATABASE_ERROR(
                "error.server.unexpected.database-error.title",
                "error.server.unexpected.database-error.msg",
                null),
        EXTERNAL_SERVICE_ERROR(
                "error.server.unexpected.external-service-error.title",
                "error.server.unexpected.external-service-error.msg",
                null);

        private final String messageKey;
        private final String titleKey;
        private final String messageCause;

        UnexpectedExceptionType(String titleKey, String messageKey, String messageCause) {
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

    public UnexpectedException(UnexpectedExceptionType type) {
        super(type);
    }

    public UnexpectedException(UnexpectedExceptionType type, Throwable cause) {
        super(type, cause);
    }

    public UnexpectedException(UnexpectedExceptionType type, String message, Throwable cause) {
        super(type, message, cause);
    }

    public UnexpectedException(
            UnexpectedExceptionType type, String message, Throwable cause, Object... keyParams) {
        super(type, message, cause, keyParams);
    }

    public UnexpectedException(UnexpectedExceptionType type, Object[] valueParams, Object... keyParams) {
        super(type, valueParams, keyParams);
    }

    public UnexpectedException(UnexpectedExceptionType type, Object... valueParams) {
        super(type, valueParams);
    }
}
