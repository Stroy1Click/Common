package ru.stroy1click.common.config;

import org.modelmapper.ModelMapper;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import ru.stroy1click.common.validator.ImageValidator;

@AutoConfiguration
public class CommonAutoConfiguration {

    @Bean
    public ImageValidator imageValidator(MessageSource messageSource) {
        return new ImageValidator(messageSource);
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
