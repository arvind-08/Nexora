package com.nexora.backend.content.repository;

import com.nexora.backend.content.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ContentRepository
        extends JpaRepository<Content, UUID> {

    List<Content> findByPublishedTrue();
    Page<Content> findAll(Pageable pageable);
    Page<Content> findByCategoryId(
            UUID categoryId,
            Pageable pageable
    );

    Page<Content> findByTitleContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );
}