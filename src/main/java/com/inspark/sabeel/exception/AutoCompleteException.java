package com.inspark.sabeel.exception;

import java.io.Serial;

public class AutoCompleteException extends ApplicationException {
    @Serial
    private static final long serialVersionUID = 5477619054099558741L;

    public AutoCompleteException(ExceptionType type) {
        super(type);
    }

    protected AutoCompleteException(ExceptionType type, Object[] valueParams, Object... keyParams) {
        super(type, valueParams, keyParams);
    }

    protected AutoCompleteException(ExceptionType type, Throwable cause, Object[] valueParams, Object... keyParams) {
        super(type, cause, valueParams, keyParams);
    }

    protected AutoCompleteException(ExceptionType type, Throwable cause) {
        super(type, cause);
    }

    protected AutoCompleteException(ExceptionType type, String message, Throwable cause, Object... keyParams) {
        super(type, message, cause, keyParams);
    }

    protected AutoCompleteException(ExceptionType type, Throwable cause, Object... valueParams) {
        super(type, cause, valueParams);
    }

    public AutoCompleteException(ExceptionType type, String message) {
        super(type, message);
    }

    public enum AutoCompleteExceptionType implements ExceptionType {
        AUTO_COMPLETE_ERROR(
                "error.server.auto-complete.title", "error.server.auto-complete.msg", "Error in auto complete service");

        private final String messageKey;
        private final String titleKey;
        private final String messageCause;

        AutoCompleteExceptionType(String titleKey, String messageKey, String messageCause) {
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
