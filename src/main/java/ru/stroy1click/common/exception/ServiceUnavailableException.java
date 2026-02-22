package ru.stroy1click.common.exception;

public class ServiceUnavailableException extends RuntimeException {

    public ServiceUnavailableException(){
        super();
    }

    public ServiceUnavailableException(String message) {
        super(message);
    }

    public ServiceUnavailableException(Throwable cause) {
        super(cause);
    }
}
