package com.example.local_ai_hub.dto;

import java.time.LocalDateTime;

public record SessionResponse(
        Long id,
        String title,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}