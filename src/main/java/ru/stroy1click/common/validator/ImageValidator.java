package ru.stroy1click.common.validator;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import ru.stroy1click.common.exception.ValidationException;

import java.util.List;
import java.util.Locale;

@Component
@RequiredArgsConstructor
public class ImageValidator {

    private final MessageSource messageSource;

    public void validateImage(MultipartFile image){
        if(image == null){
            throw throwException();
        }
    }

    public void validateImages(List<MultipartFile> images) {
        if (images == null || images.isEmpty()) {
            throw throwException();
        }
    }

    private ValidationException throwException() {
        return new ValidationException(
                messageSource.getMessage(
                        "error.multipart-file.not_null",
                        null,
                        Locale.getDefault()
                )
        );
    }
}
