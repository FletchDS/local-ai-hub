package com.example.local_ai_hub.mapper;

import com.example.local_ai_hub.dto.ChatMessageDto;
import com.example.local_ai_hub.entity.ChatMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatMessageMapper {
    @Mapping(source = "session.id", target = "sessionId")
    ChatMessageDto toDto(ChatMessage entity);

    List<ChatMessageDto> toDtoList(List<ChatMessage> entities);
}
