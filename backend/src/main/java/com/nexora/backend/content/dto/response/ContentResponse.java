package com.nexora.backend.content.dto.response;

import com.nexora.backend.content.entity.ContentType;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ContentResponse {

    private UUID id;

    private String title;

    private String author;

    private String description;

    private String thumbnailUrl;

    private Integer totalPages;

    private ContentType contentType;

    private boolean free;

    private Integer previewPages;

    private Long totalViews;

    private CategoryResponse category;
}