package com.saas.ai.dto;

import java.time.LocalDateTime;

public class ChatMessageDto {
    private Long id;
    private String userMessage;
    private String aiResponse;
    private LocalDateTime createdAt;

    public ChatMessageDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUserMessage() { return userMessage; }
    public void setUserMessage(String userMessage) { this.userMessage = userMessage; }
    public String getAiResponse() { return aiResponse; }
    public void setAiResponse(String aiResponse) { this.aiResponse = aiResponse; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
