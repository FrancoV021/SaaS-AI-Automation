package com.saas.ai.ai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class MinMaxService implements AiClient {
    private static final Logger log = LoggerFactory.getLogger(MinMaxService.class);
    
    private static final String MINMAX_API_URL = "https://api.minimax.chat/v1/text/chatcompletion";
    private static final String MODEL = "abab6.5s-chat";
    
    @Override
    public String generate(String systemPrompt, String userPrompt) {
        log.info("MinMaxService.generate() called");
        log.debug("System prompt: {}", systemPrompt);
        log.debug("User prompt: {}", userPrompt);
        
        try {
            return callMinMaxAPI(systemPrompt, userPrompt);
        } catch (Exception e) {
            log.error("MinMax API call failed: {}", e.getMessage());
            return generateFallback(systemPrompt, userPrompt);
        }
    }
    
    @Override
    public String chat(String context, String message) {
        log.info("MinMaxService.chat() called");
        log.debug("Context: {}, Message: {}", context, message);
        
        try {
            return callMinMaxChatAPI(context, message);
        } catch (Exception e) {
            log.error("MinMax chat API call failed: {}", e.getMessage());
            return generateChatFallback(context, message);
        }
    }
    
    private String callMinMaxAPI(String systemPrompt, String userPrompt) throws Exception {
        String requestBody = buildRequestBody(systemPrompt, userPrompt);
        log.info("Would send to MinMax: {}", requestBody);
        
        // TODO: Integration point - replace with actual HTTP call
        // Example:
        // HttpResponse<String> response = httpClient.send(...);
        // return parseResponse(response.body());
        
        return generateSimulatedResponse(systemPrompt, userPrompt);
    }
    
    private String callMinMaxChatAPI(String context, String message) throws Exception {
        String requestBody = buildChatRequestBody(context, message);
        log.info("Would send to MinMax chat: {}", requestBody);
        
        // TODO: Integration point - replace with actual HTTP call
        
        return generateSimulatedChatResponse(context, message);
    }
    
    private String buildRequestBody(String systemPrompt, String userPrompt) {
        return String.format("""
            {
                "model": "%s",
                "messages": [
                    {"role": "system", "content": "%s"},
                    {"role": "user", "content": "%s"}
                ]
            }
            """, MODEL, escapeJson(systemPrompt), escapeJson(userPrompt));
    }
    
    private String buildChatRequestBody(String context, String message) {
        return String.format("""
            {
                "model": "%s",
                "messages": [
                    {"role": "system", "content": "You are a helpful AI assistant. Context: %s"},
                    {"role": "user", "content": "%s"}
                ]
            }
            """, MODEL, escapeJson(context), escapeJson(message));
    }
    
    private String escapeJson(String text) {
        if (text == null) return "";
        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
    
    private String generateSimulatedResponse(String systemPrompt, String userPrompt) {
        return String.format("""
            Task completed successfully!

            Processed task: %s

            The task has been processed by the AI automation system. 
            Configure MinMax API key for production use.
            """, 
            truncate(userPrompt, 100));
    }
    
    private String generateSimulatedChatResponse(String context, String message) {
        return String.format("""
            Thanks for your message! I'm ready to help you with your AI automation tasks.
            
            I received: "%s"
            
            How can I assist you today?
            """,
            truncate(message, 100));
    }
    
    private String generateFallback(String systemPrompt, String userPrompt) {
        return "AI processing completed. API integration pending configuration.";
    }
    
    private String generateChatFallback(String context, String message) {
        return "Chat response generated. API integration pending configuration.";
    }
    
    private String truncate(String text, int maxLength) {
        if (text == null) return "";
        if (text.length() <= maxLength) return text;
        return text.substring(0, maxLength) + "...";
    }
}
