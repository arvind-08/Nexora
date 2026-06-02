package com.nexora.backend.content.service;

import com.nexora.backend.content.dto.request.CreateContentRequest;
import com.nexora.backend.content.dto.response.CategoryResponse;
import com.nexora.backend.content.dto.response.ContentResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;
import com.nexora.backend.content.dto.request.UploadContentRequest;
import org.springframework.web.multipart.MultipartFile;

public interface ContentService {

    List<CategoryResponse> getAllCategories();

    ContentResponse createContent(CreateContentRequest request);

    List<ContentResponse> getAllContent();

    ContentResponse getContentById(UUID contentId);

    Page<ContentResponse> getContents(
        int page,
        int size
    );

    Page<ContentResponse> getContentsByCategory(
        UUID categoryId,
        int page,
        int size
    );

    Page<ContentResponse> searchContent(
        String keyword,
        int page,
        int size
    );

    ContentResponse uploadContent(
        UploadContentRequest request,
        MultipartFile pdfFile,
        MultipartFile thumbnail
    );
}

