package com.saas.ai.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String result;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
    private Long agentId;
    private List<ExecutionStepResponse> executionSteps = new ArrayList<>();

    public TaskResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    public Long getAgentId() { return agentId; }
    public void setAgentId(Long agentId) { this.agentId = agentId; }
    public List<ExecutionStepResponse> getExecutionSteps() { return executionSteps; }
    public void setExecutionSteps(List<ExecutionStepResponse> executionSteps) { this.executionSteps = executionSteps; }
}
