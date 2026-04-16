package com.saas.ai.service;

import com.saas.ai.ai.AiClient;
import com.saas.ai.entity.*;
import com.saas.ai.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.util.concurrent.Future;

@Service
public class AiService {
    private static final Logger log = LoggerFactory.getLogger(AiService.class);
    
    private final TaskRepository taskRepository;
    private final ExecutionStepRepository executionStepRepository;
    private final AiClient aiClient;
    private final WebSocketService webSocketService;

    public AiService(TaskRepository taskRepository, 
                     ExecutionStepRepository executionStepRepository,
                     AiClient aiClient,
                     WebSocketService webSocketService) {
        this.taskRepository = taskRepository;
        this.executionStepRepository = executionStepRepository;
        this.aiClient = aiClient;
        this.webSocketService = webSocketService;
    }

    @Async("taskExecutor")
    public Future<Void> processTaskAsync(Long taskId) {
        processTask(taskId);
        return new AsyncResult<>(null);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processTask(Long taskId) {
        log.info("Starting task processing for taskId: {}", taskId);
        
        Task task = taskRepository.findByIdWithAgent(taskId).orElse(null);
        if (task == null) {
            log.error("Task not found: {}", taskId);
            return;
        }

        try {
            task.setStatus(Task.TaskStatus.RUNNING);
            taskRepository.save(task);
            webSocketService.sendTaskStatusUpdate(task.getAgent().getUser().getId(), taskId, "RUNNING", null);
            
            log.info("Task {} status set to RUNNING", taskId);
            
            String agentGoal = task.getAgent() != null ? task.getAgent().getGoal() : "Help the user";
            String taskTitle = task.getTitle();
            String taskDesc = task.getDescription();
            
            addExecutionStep(task, 1, "Analyzing task", "Analyzing: " + taskTitle);
            log.info("Step 1: Analyzing task {}", taskTitle);
            
            String systemPrompt = String.format(
                "You are an AI agent with the goal: %s",
                agentGoal != null ? agentGoal : "Help the user"
            );
            String userPrompt = String.format(
                "Task: %s\nDescription: %s\n\nPlease complete this task and provide the result.",
                taskTitle,
                taskDesc != null ? taskDesc : ""
            );
            
            addExecutionStep(task, 2, "Processing with AI", "Calling AI service...");
            log.info("Step 2: Calling AI for task {}", taskId);
            
            String result = aiClient.generate(systemPrompt, userPrompt);
            
            addExecutionStep(task, 3, "Generating result", "Result generated successfully");
            
            task.setResult(result);
            task.setStatus(Task.TaskStatus.COMPLETED);
            task.setCompletedAt(java.time.LocalDateTime.now());
            webSocketService.sendTaskStatusUpdate(task.getAgent().getUser().getId(), taskId, "COMPLETED", result);
            
            log.info("Task {} COMPLETED successfully", taskId);
            
        } catch (Exception e) {
            log.error("Error processing task {}: {}", taskId, e.getMessage(), e);
            task.setStatus(Task.TaskStatus.FAILED);
            task.setResult("Error: " + e.getMessage());
            addExecutionStep(task, 1, "Error", e.getMessage());
            webSocketService.sendTaskStatusUpdate(task.getAgent().getUser().getId(), taskId, "FAILED", e.getMessage());
        }
        
        taskRepository.save(task);
        log.info("Task {} saved with status {}", taskId, task.getStatus());
    }

    private void addExecutionStep(Task task, int stepNum, String action, String output) {
        ExecutionStep step = new ExecutionStep();
        step.setTask(task);
        step.setStepNumber(stepNum);
        step.setAction(action);
        step.setOutput(output);
        executionStepRepository.save(step);
    }

    public String chat(String userMessage, String context) {
        return aiClient.chat(context, userMessage);
    }
}
