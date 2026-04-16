package com.saas.ai.ai;

public interface AiClient {
    /**
     * Generate AI response for a task
     * @param systemPrompt Agent's goal/role
     * @param userPrompt Task description
     * @return AI generated response
     */
    String generate(String systemPrompt, String userPrompt);
    
    /**
     * Chat with AI assistant
     * @param context Context information
     * @param message User message
     * @return AI response
     */
    String chat(String context, String message);
}
