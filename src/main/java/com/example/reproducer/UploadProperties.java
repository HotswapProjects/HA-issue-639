package com.example.reproducer;

import java.util.List;
import org.apache.tika.mime.MediaType;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "my.property.upload")
public record UploadProperties(List<MediaType> allowedMediaTypes) {
}
