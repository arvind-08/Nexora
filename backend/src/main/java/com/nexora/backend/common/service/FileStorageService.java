package com.nexora.backend.common.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

    String storeBook(MultipartFile file);

    String storeThumbnail(MultipartFile file);
}