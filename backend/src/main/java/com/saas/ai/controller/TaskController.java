package com.saas.ai.controller;

import com.saas.ai.dto.*;
import com.saas.ai.security.UserPrincipal;
import com.saas.ai.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody TaskRequest request) {
        return ResponseEntity.ok(taskService.createTask(principal.getUserId(), request));
    }

    @GetMapping("/agent/{agentId}")
    public ResponseEntity<List<TaskResponse>> getAgentTasks(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long agentId) {
        return ResponseEntity.ok(taskService.getAgentTasks(principal.getUserId(), agentId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTask(principal.getUserId(), id));
    }

    @GetMapping("/{id}/steps")
    public ResponseEntity<List<ExecutionStepResponse>> getTaskSteps(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskSteps(principal.getUserId(), id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long id) {
        taskService.deleteTask(principal.getUserId(), id);
        return ResponseEntity.noContent().build();
    }
}
