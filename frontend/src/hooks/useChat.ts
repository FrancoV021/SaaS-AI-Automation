import { useState, useCallback } from 'react';
import { chatApi } from '../services/api';
import type { ChatMessage } from '../types';

export function useChat() {
  const [messages, setMessages] = useState<ChatMessage[]>([]);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const sendMessage = useCallback(async (message: string) => {
    setIsLoading(true);
    setError(null);
    try {
      const response = await chatApi.send(message);
      setMessages(response.history || []);
      return response;
    } catch (e) {
      setError(e instanceof Error ? e.message : 'Failed to send message');
      throw e;
    } finally {
      setIsLoading(false);
    }
  }, []);

  const loadHistory = useCallback(async () => {
    try {
      const history = await chatApi.getHistory();
      setMessages(history);
    } catch (e) {
      setError(e instanceof Error ? e.message : 'Failed to load chat history');
    }
  }, []);

  return { messages, isLoading, error, sendMessage, loadHistory };
}
