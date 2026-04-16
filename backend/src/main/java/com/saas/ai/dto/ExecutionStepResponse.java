package com.saas.ai.dto;

public class ExecutionStepResponse {
    private Long id;
    private Integer stepNumber;
    private String action;
    private String output;

    public ExecutionStepResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getStepNumber() { return stepNumber; }
    public void setStepNumber(Integer stepNumber) { this.stepNumber = stepNumber; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getOutput() { return output; }
    public void setOutput(String output) { this.output = output; }
}
