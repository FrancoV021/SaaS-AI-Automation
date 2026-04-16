import { useState, useEffect, useCallback } from 'react';
import { agentsApi } from '../services/api';
import type { Agent } from '../types';

export function useAgents() {
  const [agents, setAgents] = useState<Agent[]>([]);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const loadAgents = useCallback(async () => {
    setIsLoading(true);
    setError(null);
    try {
      const data = await agentsApi.getAll();
      setAgents(data);
    } catch (e) {
      setError(e instanceof Error ? e.message : 'Failed to load agents');
    } finally {
      setIsLoading(false);
    }
  }, []);

  useEffect(() => {
    loadAgents();
  }, [loadAgents]);

  const createAgent = async (name: string, goal: string): Promise<Agent> => {
    const newAgent = await agentsApi.create(name, goal);
    setAgents((prev) => [...prev, newAgent]);
    return newAgent;
  };

  const deleteAgent = async (id: number): Promise<void> => {
    await agentsApi.delete(id);
    setAgents((prev) => prev.filter((a) => a.id !== id));
  };

  return { agents, isLoading, error, loadAgents, createAgent, deleteAgent };
}
