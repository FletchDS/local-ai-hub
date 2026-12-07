package com.example.local_ai_hub.repository;

import com.example.local_ai_hub.entity.AiModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AiModelRepository extends JpaRepository<AiModel, Long> {
    Optional<AiModel> findByName(String name);
}
