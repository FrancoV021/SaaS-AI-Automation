package com.saas.ai.dto;

import java.util.ArrayList;
import java.util.List;

public class ChatResponse {
    private String response;
    private List<ChatMessageDto> history = new ArrayList<>();

    public ChatResponse() {}

    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }
    public List<ChatMessageDto> getHistory() { return history; }
    public void setHistory(List<ChatMessageDto> history) { this.history = history; }
}
