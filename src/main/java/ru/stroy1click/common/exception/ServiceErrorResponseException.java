package ru.stroy1click.common.exception;

public class ServiceErrorResponseException extends RuntimeException {

    public ServiceErrorResponseException() {
        super();
    }

    public ServiceErrorResponseException(String message) {
        super(message);
    }
}
