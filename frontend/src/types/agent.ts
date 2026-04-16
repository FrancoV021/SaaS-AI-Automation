export interface Agent {
  id: number;
  name: string;
  goal: string;
  createdAt: string;
}

export interface CreateAgentRequest {
  name: string;
  goal: string;
}
