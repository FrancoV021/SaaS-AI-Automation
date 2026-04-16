import axios, { AxiosError } from 'axios';
import type { AuthResponse, Agent, Task, ChatMessage, ChatResponse } from '../types';

export interface ApiError {
  message: string;
  status?: number;
}

export interface StandardResponse<T> {
  success: boolean;
  message?: string;
  data?: T;
}

const api = axios.create({
  baseURL: '/api',
  headers: { 'Content-Type': 'application/json' },
});

let toastCallback: ((message: string, type: 'success' | 'error' | 'info') => void) | null = null;

export function setToastHandler(handler: (message: string, type: 'success' | 'error' | 'info') => void) {
  toastCallback = handler;
}

api.interceptors.request.use((config) => {
  const stored = localStorage.getItem('user');
  if (stored) {
    const user = JSON.parse(stored);
    if (user.token) {
      config.headers.Authorization = `Bearer ${user.token}`;
    }
  }
  return config;
});

export function isApiError(error: unknown): error is ApiError {
  return typeof error === 'object' && error !== null && 'message' in error;
}

api.interceptors.response.use(
  (response) => response,
  (error: AxiosError) => {
    const status = error.response?.status;
    const data = error.response?.data as Record<string, unknown>;
    let message = data?.message as string || data?.error as string || 'An error occurred';

    if (status === 401) {
      localStorage.removeItem('user');
      window.location.href = '/';
      return Promise.reject(error);
    }

    if (status === 500) {
      message = 'Server error. Please try again later.';
    } else if (!error.response) {
      message = 'Network error. Please check your connection.';
    }

    toastCallback?.(message, 'error');
    return Promise.reject(error);
  }
);

export const authApi = {
  login: async (email: string, password: string): Promise<AuthResponse> => {
    const response = await api.post<AuthResponse>('/auth/login', { email, password });
    return response.data;
  },
  register: async (email: string, password: string): Promise<AuthResponse> => {
    const response = await api.post<AuthResponse>('/auth/register', { email, password });
    return response.data;
  },
};

export const agentsApi = {
  getAll: async (): Promise<Agent[]> => {
    const response = await api.get<Agent[]>('/agents');
    return response.data;
  },
  create: async (name: string, goal: string): Promise<Agent> => {
    const response = await api.post<Agent>('/agents', { name, goal });
    return response.data;
  },
  delete: async (id: number): Promise<void> => {
    await api.delete(`/agents/${id}`);
  },
};

export const tasksApi = {
  getByAgent: async (agentId: number): Promise<Task[]> => {
    const response = await api.get<Task[]>(`/tasks/agent/${agentId}`);
    return response.data;
  },
  create: async (title: string, description: string, agentId: number): Promise<Task> => {
    const response = await api.post<Task>('/tasks', { title, description, agentId });
    return response.data;
  },
  get: async (id: number): Promise<Task> => {
    const response = await api.get<Task>(`/tasks/${id}`);
    return response.data;
  },
  delete: async (id: number): Promise<void> => {
    await api.delete(`/tasks/${id}`);
  },
};

export const chatApi = {
  send: async (message: string): Promise<ChatResponse> => {
    const response = await api.post<ChatResponse>('/chat', { message });
    return response.data;
  },
  getHistory: async (): Promise<ChatMessage[]> => {
    const response = await api.get<ChatMessage[]>('/chat/history');
    return response.data;
  },
};

export default api;
