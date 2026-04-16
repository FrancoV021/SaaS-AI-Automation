export interface ChatMessage {
  id: number;
  userMessage: string;
  aiResponse: string;
  createdAt: string;
}

export interface ChatRequest {
  message: string;
}

export interface ChatResponse {
  response: string;
  history: ChatMessage[];
}
