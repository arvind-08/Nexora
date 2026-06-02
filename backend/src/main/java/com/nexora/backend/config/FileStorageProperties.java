package com.nexora.backend.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Getter
@Component
public class FileStorageProperties {

    @Value("${file.upload.book-path}")
    private String bookPath;

    @Value("${file.upload.thumbnail-path}")
    private String thumbnailPath;
}