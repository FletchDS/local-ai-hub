package com.example.local_ai_hub.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ai_models", indexes = {
        @Index(name = "idx_model_name", columnList = "name", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AiModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private Integer requiredRamMb;
    private Integer requiredVramMb;
    private Boolean isAvailable;
}
