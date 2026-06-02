package com.nexora.backend.content.dto.request;

import com.nexora.backend.content.entity.ContentType;
import lombok.Data;

import java.util.UUID;

@Data
public class UploadContentRequest {

    private String title;

    private String author;

    private String description;

    private UUID categoryId;

    private ContentType contentType;

    private Boolean free;

    private Integer previewPages;
}