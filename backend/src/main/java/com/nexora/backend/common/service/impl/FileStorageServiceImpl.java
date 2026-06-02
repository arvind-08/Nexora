package com.nexora.backend.common.service.impl;

import com.nexora.backend.common.service.FileStorageService;
import com.nexora.backend.config.FileStorageProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileStorageServiceImpl
        implements FileStorageService {

    private final FileStorageProperties properties;

    @Override
    public String storeBook(
            MultipartFile file
    ) {

        return saveFile(
                file,
                properties.getBookPath()
        );
    }

    @Override
    public String storeThumbnail(
            MultipartFile file
    ) {

        return saveFile(
                file,
                properties.getThumbnailPath()
        );
    }

    private String saveFile(
            MultipartFile file,
            String directory
    ) {

        try {

            String extension =
                    file.getOriginalFilename()
                            .substring(
                                    file.getOriginalFilename()
                                            .lastIndexOf(".")
                            );

            String fileName =
                    UUID.randomUUID()
                    + extension;

            Path path =
                    Path.of(directory, fileName);

            Files.copy(
                    file.getInputStream(),
                    path,
                    StandardCopyOption.REPLACE_EXISTING
            );

            return fileName;

        } catch (IOException ex) {

            throw new RuntimeException(
                    "File upload failed"
            );
        }
    }
}