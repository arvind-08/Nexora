package com.nexora.backend.content.dto.request;

import com.nexora.backend.content.entity.ContentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateContentRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    private String description;

    @NotNull
    private UUID categoryId;

    @NotNull
    private ContentType contentType;

    private boolean free;

    private Integer previewPages;
}