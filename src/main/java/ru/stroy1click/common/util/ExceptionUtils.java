package ru.stroy1click.common.util;

import ru.stroy1click.common.exception.AlreadyExistsException;
import ru.stroy1click.common.exception.NotFoundException;
import ru.stroy1click.common.exception.ValidationException;

public class ExceptionUtils {

    public static NotFoundException notFound(String message, Object param){
         throw new NotFoundException(message, param);
    }

    public static ValidationException validationException(String message, Object param){
        throw new ValidationException(message, param);
    }

    public static AlreadyExistsException alreadyExists(String message, Object param){
        throw new AlreadyExistsException(message, param);
    }
}
