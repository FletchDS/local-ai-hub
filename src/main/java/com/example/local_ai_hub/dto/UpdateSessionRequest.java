package com.example.local_ai_hub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateSessionRequest(
        @NotBlank(message = "Название чата не может быть пустым")
        @Size(max = 100, message = "Название чата не должно превышать 100 символов")
        String title
) {}