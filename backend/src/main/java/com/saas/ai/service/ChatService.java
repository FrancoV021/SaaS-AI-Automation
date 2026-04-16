package com.saas.ai.service;

import com.saas.ai.dto.*;
import com.saas.ai.entity.*;
import com.saas.ai.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {
    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;
    private final AiService aiService;

    public ChatService(ChatMessageRepository chatMessageRepository, UserRepository userRepository, AiService aiService) {
        this.chatMessageRepository = chatMessageRepository;
        this.userRepository = userRepository;
        this.aiService = aiService;
    }

    @Transactional
    public ChatResponse chat(Long userId, ChatRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String context = "User ID: " + userId;
        String aiResponse = aiService.chat(request.getMessage(), context);
        
        ChatMessage message = new ChatMessage();
        message.setUserMessage(request.getMessage());
        message.setAiResponse(aiResponse);
        message.setUser(user);
        chatMessageRepository.save(message);
        
        List<ChatMessageDto> history = new ArrayList<>();
        for (ChatMessage msg : chatMessageRepository.findByUserIdOrderByCreatedAtAsc(userId)) {
            ChatMessageDto dto = new ChatMessageDto();
            dto.setId(msg.getId());
            dto.setUserMessage(msg.getUserMessage());
            dto.setAiResponse(msg.getAiResponse());
            dto.setCreatedAt(msg.getCreatedAt());
            history.add(dto);
        }
        
        ChatResponse response = new ChatResponse();
        response.setResponse(aiResponse);
        response.setHistory(history);
        return response;
    }

    public List<ChatMessageDto> getChatHistory(Long userId) {
        List<ChatMessageDto> history = new ArrayList<>();
        for (ChatMessage msg : chatMessageRepository.findByUserIdOrderByCreatedAtAsc(userId)) {
            ChatMessageDto dto = new ChatMessageDto();
            dto.setId(msg.getId());
            dto.setUserMessage(msg.getUserMessage());
            dto.setAiResponse(msg.getAiResponse());
            dto.setCreatedAt(msg.getCreatedAt());
            history.add(dto);
        }
        return history;
    }
}
