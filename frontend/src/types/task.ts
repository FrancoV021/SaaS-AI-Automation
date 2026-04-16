export interface Task {
  id: number;
  title: string;
  description: string;
  status: TaskStatus;
  result: string | null;
  createdAt: string;
  completedAt: string | null;
  agentId: number;
  executionSteps: ExecutionStep[];
}

export type TaskStatus = 'PENDING' | 'RUNNING' | 'COMPLETED' | 'FAILED';

export interface ExecutionStep {
  id: number;
  stepNumber: number;
  action: string;
  output: string;
}

export interface CreateTaskRequest {
  title: string;
  description: string;
  agentId: number;
}
