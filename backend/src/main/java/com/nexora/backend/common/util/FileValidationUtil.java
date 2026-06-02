package com.nexora.backend.common.util;

import com.nexora.backend.common.exception.FileUploadException;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public class FileValidationUtil {

    private static final List<String> PDF_TYPES =
            List.of("application/pdf");

    private static final List<String> IMAGE_TYPES =
            List.of(
                    "image/jpeg",
                    "image/png",
                    "image/webp"
            );

    public static void validatePdf(
            MultipartFile file
    ) {

        if (file == null || file.isEmpty()) {
            throw new FileUploadException(
                    "PDF file is required"
            );
        }

        if (!PDF_TYPES.contains(
                file.getContentType()
        )) {

            throw new FileUploadException(
                    "Only PDF files are allowed"
            );
        }
    }

    public static void validateImage(
            MultipartFile file
    ) {

        if (file == null || file.isEmpty()) {
            throw new FileUploadException(
                    "Thumbnail is required"
            );
        }

        if (!IMAGE_TYPES.contains(
                file.getContentType()
        )) {

            throw new FileUploadException(
                    "Only JPG, PNG, WEBP images are allowed"
            );
        }
    }
}