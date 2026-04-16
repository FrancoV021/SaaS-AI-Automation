package com.saas.ai.service;

import com.saas.ai.dto.*;
import com.saas.ai.entity.*;
import com.saas.ai.exception.*;
import com.saas.ai.repository.*;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final AgentRepository agentRepository;
    private final ExecutionStepRepository executionStepRepository;
    private final AiService aiService;
    private final WebSocketService webSocketService;

    public TaskService(TaskRepository taskRepository, AgentRepository agentRepository, 
                       ExecutionStepRepository executionStepRepository, AiService aiService,
                       WebSocketService webSocketService) {
        this.taskRepository = taskRepository;
        this.agentRepository = agentRepository;
        this.executionStepRepository = executionStepRepository;
        this.aiService = aiService;
        this.webSocketService = webSocketService;
    }

    @Transactional
    public TaskResponse createTask(Long userId, TaskRequest request) {
        Agent agent = agentRepository.findById(request.getAgentId())
                .orElseThrow(() -> new EntityNotFoundException("Agent not found"));
        if (!agent.getUser().getId().equals(userId)) {
            throw new InvalidCredentialsException("Access denied");
        }
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setAgent(agent);
        task.setStatus(Task.TaskStatus.PENDING);
        task = taskRepository.save(task);
        
        TaskResponse response = toResponse(task);
        webSocketService.sendTaskStatusUpdate(userId, task.getId(), "PENDING", null);
        aiService.processTaskAsync(task.getId());
        return response;
    }

    public void broadcastTaskUpdate(Long userId, Long taskId, String status, String result) {
        webSocketService.sendTaskStatusUpdate(userId, taskId, status, result);
    }

    public List<TaskResponse> getAgentTasks(Long userId, Long agentId) {
        Agent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new EntityNotFoundException("Agent not found"));
        if (!agent.getUser().getId().equals(userId)) {
            throw new InvalidCredentialsException("Access denied");
        }
        List<TaskResponse> responses = new ArrayList<>();
        for (Task task : taskRepository.findByAgentId(agentId)) {
            responses.add(toResponse(task));
        }
        return responses;
    }

    public TaskResponse getTask(Long userId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));
        if (!task.getAgent().getUser().getId().equals(userId)) {
            throw new InvalidCredentialsException("Access denied");
        }
        return toResponse(task);
    }

public List<ExecutionStepResponse> getTaskSteps(Long userId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));
        if (!task.getAgent().getUser().getId().equals(userId)) {
            throw new InvalidCredentialsException("Access denied");
        }
        List<ExecutionStepResponse> steps = new ArrayList<>();
        for (ExecutionStep step : executionStepRepository.findByTaskIdOrderByStepNumberAsc(taskId)) {
            ExecutionStepResponse stepResponse = new ExecutionStepResponse();
            stepResponse.setId(step.getId());
            stepResponse.setStepNumber(step.getStepNumber());
            stepResponse.setAction(step.getAction());
            stepResponse.setOutput(step.getOutput());
            steps.add(stepResponse);
        }
        return steps;
    }

    @Transactional
    public void deleteTask(Long userId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));
        if (!task.getAgent().getUser().getId().equals(userId)) {
            throw new InvalidCredentialsException("Access denied");
        }
        executionStepRepository.deleteAll(executionStepRepository.findByTaskIdOrderByStepNumberAsc(taskId));
        taskRepository.delete(task);
    }

    private TaskResponse toResponse(Task task) {
        List<ExecutionStepResponse> steps = new ArrayList<>();
        for (ExecutionStep step : executionStepRepository.findByTaskIdOrderByStepNumberAsc(task.getId())) {
            ExecutionStepResponse stepResponse = new ExecutionStepResponse();
            stepResponse.setId(step.getId());
            stepResponse.setStepNumber(step.getStepNumber());
            stepResponse.setAction(step.getAction());
            stepResponse.setOutput(step.getOutput());
            steps.add(stepResponse);
        }
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus().name());
        response.setResult(task.getResult());
        response.setCreatedAt(task.getCreatedAt());
        response.setCompletedAt(task.getCompletedAt());
        response.setAgentId(task.getAgent().getId());
        response.setExecutionSteps(steps);
        return response;
    }
}
