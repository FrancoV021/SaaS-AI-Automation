package com.saas.ai.dto;

public class AgentRequest {
    private String name;
    private String goal;

    public AgentRequest() {}
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }
}
