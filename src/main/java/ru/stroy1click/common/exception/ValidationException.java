package ru.stroy1click.common.exception;

import lombok.Getter;

@Getter
public class ValidationException extends RuntimeException {

    private final String messageKey;

    private final Object[] args;

    private final boolean isRawMessage;

    public ValidationException(String messageKey, Object... args) {
        super(messageKey);
        this.messageKey = messageKey;
        this.args = args;
        isRawMessage = false;
    }

    public ValidationException(String message) { // для BindingResult
        super(message);
        messageKey = message;
        args = new Object[0];
        isRawMessage = true;
    }
}