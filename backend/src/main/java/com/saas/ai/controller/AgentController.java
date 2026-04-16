package com.saas.ai.controller;

import com.saas.ai.dto.*;
import com.saas.ai.security.UserPrincipal;
import com.saas.ai.service.AgentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agents")
public class AgentController {
    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping
    public ResponseEntity<AgentResponse> createAgent(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestBody AgentRequest request) {
        return ResponseEntity.ok(agentService.createAgent(principal.getUserId(), request));
    }

    @GetMapping
    public ResponseEntity<List<AgentResponse>> getUserAgents(
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(agentService.getUserAgents(principal.getUserId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgentResponse> getAgent(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long id) {
        return ResponseEntity.ok(agentService.getAgent(principal.getUserId(), id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgent(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable Long id) {
        agentService.deleteAgent(principal.getUserId(), id);
        return ResponseEntity.noContent().build();
    }
}
