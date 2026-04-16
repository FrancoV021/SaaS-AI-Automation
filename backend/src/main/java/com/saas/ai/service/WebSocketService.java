package com.saas.ai.service;

import com.saas.ai.dto.TaskUpdateMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class WebSocketService {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void sendTaskUpdate(Long userId, TaskUpdateMessage message) {
        messagingTemplate.convertAndSend("/topic/user-" + userId, message);
    }

    public void sendTaskStatusUpdate(Long userId, Long taskId, String status, String result) {
        TaskUpdateMessage message = new TaskUpdateMessage();
        message.setTaskId(taskId);
        message.setStatus(status);
        message.setResult(result);
        messagingTemplate.convertAndSend("/topic/user-" + userId, message);
    }
}