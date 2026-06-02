package com.nexora.backend.content.service.impl;

import com.nexora.backend.content.dto.request.CreateContentRequest;
import com.nexora.backend.content.dto.response.CategoryResponse;
import com.nexora.backend.content.dto.response.ContentResponse;
import com.nexora.backend.content.entity.Category;
import com.nexora.backend.content.entity.Content;
import com.nexora.backend.content.exception.CategoryNotFoundException;
import com.nexora.backend.content.repository.CategoryRepository;
import com.nexora.backend.content.repository.ContentRepository;
import com.nexora.backend.content.service.ContentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import com.nexora.backend.content.exception.ContentNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import com.nexora.backend.content.dto.request.UploadContentRequest;
import org.springframework.web.multipart.MultipartFile;
import com.nexora.backend.common.service.FileStorageService;
import com.nexora.backend.common.util.FileValidationUtil;
import com.nexora.backend.common.exception.FileUploadException;

@Service
@RequiredArgsConstructor
public class ContentServiceImpl implements ContentService {

    private final CategoryRepository categoryRepository;
    private final ContentRepository contentRepository;
    private final FileStorageService fileStorageService;

    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(category ->
                        CategoryResponse.builder()
                                .id(category.getId())
                                .name(category.getName())
                                .description(category.getDescription())
                                .build()
                )
                .toList();
    }

    @Override
    public ContentResponse createContent(CreateContentRequest request) {
        Category category = categoryRepository
                .findById(request.getCategoryId())
                .orElseThrow(() ->
                        new CategoryNotFoundException(
                                "Category not found"
                        ));

        Content content = Content.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .description(request.getDescription())
                .category(category)
                .contentType(request.getContentType())
                .free(request.isFree())
                .previewPages(request.getPreviewPages())
                .build();

        Content savedContent = contentRepository.save(content);

        return mapToResponse(savedContent);
    }

    private ContentResponse mapToResponse(Content content) {
        return ContentResponse.builder()
                .id(content.getId())
                .title(content.getTitle())
                .author(content.getAuthor())
                .description(content.getDescription())
                .thumbnailUrl(content.getThumbnailUrl())
                .contentType(content.getContentType())
                .free(content.isFree())
                .previewPages(content.getPreviewPages())
                .totalViews(content.getTotalViews())
                .category(
                        CategoryResponse.builder()
                                .id(content.getCategory().getId())
                                .name(content.getCategory().getName())
                                .description(content.getCategory().getDescription())
                                .build()
                )
                .build();
    }

    @Override
    public List<ContentResponse> getAllContent() {

        return contentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ContentResponse getContentById(
            UUID contentId
    ) {

        Content content = contentRepository.findById(contentId)
                .orElseThrow(() ->
                        new ContentNotFoundException(
                                "Content not found"
                        ));

        return mapToResponse(content);
    }

    @Override
    public Page<ContentResponse> getContents(
                int page,
                int size
        ) {

                Pageable pageable =
                        PageRequest.of(page, size);

                return contentRepository.findAll(pageable)
                        .map(this::mapToResponse);
        }

        @Override
        public Page<ContentResponse> getContentsByCategory(
            UUID categoryId,
            int page,
            int size
        ) {

            Pageable pageable =
                    PageRequest.of(page, size);

            return contentRepository.findByCategoryId(categoryId, pageable)
                    .map(this::mapToResponse);
        }

        @Override
        public Page<ContentResponse> searchContent(
                String keyword,
                int page,
                int size
        ) {

            Pageable pageable =
                    PageRequest.of(page, size);

            return contentRepository.findByTitleContainingIgnoreCase(
                    keyword,
                    pageable
            ).map(this::mapToResponse);
        }

        @Override
        public ContentResponse uploadContent(
                UploadContentRequest request,
                MultipartFile pdfFile,
                MultipartFile thumbnail
        ) {
                FileValidationUtil.validatePdf(pdfFile);

                FileValidationUtil.validateImage(thumbnail);

                Category category = categoryRepository
                        .findById(request.getCategoryId())
                        .orElseThrow(() ->
                                new CategoryNotFoundException(
                                        "Category not found"
                                ));
                
                if (request.getPreviewPages() < 0) {

                    throw new FileUploadException(
                            "Preview pages cannot be negative"
                    );
                }

                String pdfName =
                        fileStorageService.storeBook(pdfFile);

                String thumbnailName =
                        fileStorageService.storeThumbnail(
                                thumbnail
                        );

                Content content = Content.builder()
                        .title(request.getTitle())
                        .author(request.getAuthor())
                        .description(request.getDescription())
                        .contentType(request.getContentType())
                        .category(category)
                        .free(request.getFree())
                        .previewPages(request.getPreviewPages())
                        .fileUrl(
                                "/uploads/books/" + pdfName
                        )
                        .thumbnailUrl(
                                "/uploads/thumbnails/" + thumbnailName
                        )
                        .build();
                
                Content saved =
                        contentRepository.save(content);

                return mapToResponse(saved);
        }
}