package com.example.reproducer;

import org.apache.tika.mime.MediaType;
import org.springframework.boot.context.properties.ConfigurationPropertiesBinding;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
@ConfigurationPropertiesBinding
public class StringToTikaMediaTypeConverter implements Converter<String, MediaType> {

    @Override
    public MediaType convert(String source) {
        return MediaType.parse(source);
    }
}
