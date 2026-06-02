package com.nexora.backend.content.controller;

import com.nexora.backend.common.response.ApiResponse;
import com.nexora.backend.content.dto.request.CreateContentRequest;
import com.nexora.backend.content.dto.response.CategoryResponse;
import com.nexora.backend.content.dto.response.ContentResponse;
import com.nexora.backend.content.service.ContentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import java.util.List;
import org.springframework.data.domain.Page;
import com.nexora.backend.content.entity.ContentType;
import org.springframework.web.multipart.MultipartFile;
import com.nexora.backend.content.dto.request.UploadContentRequest;

@RestController
@RequestMapping("/api/v1/content")
@RequiredArgsConstructor
public class ContentController {

    private final ContentService contentService;

    @GetMapping("/categories")
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getCategories() {

        List<CategoryResponse> categories =
                contentService.getAllCategories();

        return ResponseEntity.ok(
                ApiResponse.<List<CategoryResponse>>builder()
                        .success(true)
                        .message("Categories fetched successfully")
                        .data(categories)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ContentResponse>> createContent(
            @Valid @RequestBody CreateContentRequest request
    ) {

        ContentResponse response =
                contentService.createContent(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.<ContentResponse>builder()
                                .success(true)
                                .message("Content created successfully")
                                .data(response)
                                .build()
                );
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<ContentResponse>>>
        getAllContent() {

        List<ContentResponse> contents =
                contentService.getAllContent();

        return ResponseEntity.ok(
                ApiResponse.<List<ContentResponse>>builder()
                        .success(true)
                        .message("Content fetched successfully")
                        .data(contents)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ContentResponse>>
    getContentById(@PathVariable UUID id) {

        ContentResponse content =
                contentService.getContentById(id);

        return ResponseEntity.ok(
                ApiResponse.<ContentResponse>builder()
                        .success(true)
                        .message("Content fetched successfully")
                        .data(content)
                        .build()
        );
    }

        @GetMapping
        public ResponseEntity<ApiResponse<Page<ContentResponse>>> getContents(
                @RequestParam(defaultValue = "0") int page,
                @RequestParam(defaultValue = "10") int size
        ) {
            Page<ContentResponse> contents = contentService.getContents(page, size);
            return ResponseEntity.ok(
                    ApiResponse.<Page<ContentResponse>>builder()
                            .success(true)
                            .message("Content page fetched successfully")
                            .data(contents)
                            .build()
            );
        }

        @GetMapping("/category/{categoryId}")
        public ResponseEntity<ApiResponse<Page<ContentResponse>>> getContentsByCategory(
                @PathVariable UUID categoryId,
                @RequestParam(defaultValue = "0") int page,
                @RequestParam(defaultValue = "10") int size
        ) {
            Page<ContentResponse> contents = contentService.getContentsByCategory(categoryId, page, size);
            return ResponseEntity.ok(
                    ApiResponse.<Page<ContentResponse>>builder()
                            .success(true)
                            .message("Content page for category fetched successfully")
                            .data(contents)
                            .build()
            );
        }

        @GetMapping("/search")
        public ResponseEntity<ApiResponse<Page<ContentResponse>>> searchContent(
                @RequestParam String keyword,
                @RequestParam(defaultValue = "0") int page,
                @RequestParam(defaultValue = "10") int size
        ) {
            Page<ContentResponse> contents = contentService.searchContent(keyword, page, size);
            return ResponseEntity.ok(
                    ApiResponse.<Page<ContentResponse>>builder()
                            .success(true)
                            .message("Content search results fetched successfully")
                            .data(contents)
                            .build()
            );
        }

        @PostMapping("/upload")
        public ResponseEntity<ApiResponse<ContentResponse>>
        uploadContent(

                @RequestParam String title,

                @RequestParam String author,

                @RequestParam(required = false)
                String description,

                @RequestParam UUID categoryId,

                @RequestParam ContentType contentType,

                @RequestParam Boolean free,

                @RequestParam Integer previewPages,

                @RequestPart MultipartFile pdfFile,

                @RequestPart MultipartFile thumbnail
        ) {

                UploadContentRequest request =
                        new UploadContentRequest();

                request.setTitle(title);
                request.setAuthor(author);
                request.setDescription(description);
                request.setCategoryId(categoryId);
                request.setContentType(contentType);
                request.setFree(free);
                request.setPreviewPages(previewPages);

                ContentResponse response =
                        contentService.uploadContent(
                                request,
                                pdfFile,
                                thumbnail
                        );

                return ResponseEntity.ok(
                        ApiResponse.<ContentResponse>builder()
                                .success(true)
                                .message(
                                        "Content uploaded successfully"
                                )
                                .data(response)
                                .build()
                );
        }
}