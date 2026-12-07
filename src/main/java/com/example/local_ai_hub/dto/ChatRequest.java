package com.example.local_ai_hub.dto;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(
        @NotBlank(message = "Сообщение не может быть пустым")
        String message
) {}

