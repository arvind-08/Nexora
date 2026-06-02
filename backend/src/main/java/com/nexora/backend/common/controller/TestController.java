package com.nexora.backend.common.controller;

import com.nexora.backend.common.response.ApiResponse;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/v1/test/profile")
    public ApiResponse<String> profile(
            Authentication authentication
    ) {

        return ApiResponse.<String>builder()
                .success(true)
                .message("Authenticated user")
                .data(authentication.getName())
                .build();
    }
}