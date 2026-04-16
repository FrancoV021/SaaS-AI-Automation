import { useState, useEffect, useCallback } from 'react';
import { tasksApi } from '../services/api';
import type { Task } from '../types';

export function useTasks(agentId: number | null) {
  const [tasks, setTasks] = useState<Task[]>([]);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const loadTasks = useCallback(async () => {
    if (!agentId) {
      setTasks([]);
      return;
    }
    setIsLoading(true);
    setError(null);
    try {
      const data = await tasksApi.getByAgent(agentId);
      setTasks(data);
    } catch (e) {
      setError(e instanceof Error ? e.message : 'Failed to load tasks');
    } finally {
      setIsLoading(false);
    }
  }, [agentId]);

  useEffect(() => {
    loadTasks();
  }, [loadTasks]);

  const createTask = async (title: string, description: string): Promise<Task> => {
    if (!agentId) throw new Error('No agent selected');
    const newTask = await tasksApi.create(title, description, agentId);
    setTasks((prev) => [...prev, newTask]);
    return newTask;
  };

  const refreshTask = async (taskId: number): Promise<Task> => {
    const updated = await tasksApi.get(taskId);
    setTasks((prev) => prev.map((t) => (t.id === taskId ? updated : t)));
    return updated;
  };

  const deleteTask = async (id: number): Promise<void> => {
    await tasksApi.delete(id);
    setTasks((prev) => prev.filter((t) => t.id !== id));
  };

  return { tasks, isLoading, error, loadTasks, createTask, refreshTask, deleteTask };
}
