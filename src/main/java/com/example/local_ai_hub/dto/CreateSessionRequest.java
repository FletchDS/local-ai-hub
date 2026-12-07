package com.example.local_ai_hub.dto;

import jakarta.validation.constraints.Size;

public record CreateSessionRequest(
        @Size(max = 100, message = "Название чата не должно превышать 100 символов")
        String title
) {}