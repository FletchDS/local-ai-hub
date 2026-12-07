package com.example.local_ai_hub.dto;

import com.example.local_ai_hub.entity.enums.MessageRole;

import java.time.LocalDateTime;

public record ChatMessageDto(
        Long id,
        Long sessionId,
        MessageRole role,
        String content,
        LocalDateTime createdAt
) {}
