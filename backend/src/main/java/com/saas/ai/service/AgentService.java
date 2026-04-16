package com.saas.ai.service;

import com.saas.ai.dto.*;
import com.saas.ai.entity.Agent;
import com.saas.ai.entity.User;
import com.saas.ai.exception.EntityNotFoundException;
import com.saas.ai.exception.InvalidCredentialsException;
import com.saas.ai.repository.AgentRepository;
import com.saas.ai.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
public class AgentService {
    private final AgentRepository agentRepository;
    private final UserRepository userRepository;

    public AgentService(AgentRepository agentRepository, UserRepository userRepository) {
        this.agentRepository = agentRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public AgentResponse createAgent(Long userId, AgentRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        Agent agent = new Agent();
        agent.setName(request.getName());
        agent.setGoal(request.getGoal());
        agent.setUser(user);
        agent = agentRepository.save(agent);
        return toResponse(agent);
    }

    public List<AgentResponse> getUserAgents(Long userId) {
        List<AgentResponse> responses = new ArrayList<>();
        for (Agent agent : agentRepository.findByUserId(userId)) {
            responses.add(toResponse(agent));
        }
        return responses;
    }

    public AgentResponse getAgent(Long userId, Long agentId) {
        Agent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new EntityNotFoundException("Agent not found"));
        if (!agent.getUser().getId().equals(userId)) {
            throw new InvalidCredentialsException("Access denied");
        }
        return toResponse(agent);
    }

    @Transactional
    public void deleteAgent(Long userId, Long agentId) {
        Agent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new EntityNotFoundException("Agent not found"));
        if (!agent.getUser().getId().equals(userId)) {
            throw new InvalidCredentialsException("Access denied");
        }
        agentRepository.delete(agent);
    }

    private AgentResponse toResponse(Agent agent) {
        AgentResponse response = new AgentResponse();
        response.setId(agent.getId());
        response.setName(agent.getName());
        response.setGoal(agent.getGoal());
        response.setCreatedAt(agent.getCreatedAt());
        return response;
    }
}
