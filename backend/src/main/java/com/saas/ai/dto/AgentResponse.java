package com.saas.ai.dto;

import java.time.LocalDateTime;

public class AgentResponse {
    private Long id;
    private String name;
    private String goal;
    private LocalDateTime createdAt;

    public AgentResponse() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
