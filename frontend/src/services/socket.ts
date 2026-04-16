import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

interface TaskUpdate {
  taskId: number;
  status: string;
  result?: string;
}

let stompClient: Client | null = null;
let taskUpdateHandler: ((update: TaskUpdate) => void) | null = null;

export function connectWebSocket(userId: number, onTaskUpdate: (update: TaskUpdate) => void) {
  if (stompClient?.connected) {
    return;
  }

  taskUpdateHandler = onTaskUpdate;

  stompClient = new Client({
    webSocketFactory: () => new SockJS('/ws'),
    reconnectDelay: 5000,
    heartbeatIncoming: 4000,
    heartbeatOutgoing: 4000,
    onConnect: () => {
      console.log('Connected to WebSocket');
      stompClient?.subscribe(`/topic/user-${userId}`, (message) => {
        try {
          const update = JSON.parse(message.body) as TaskUpdate;
          taskUpdateHandler?.(update);
        } catch (e) {
          console.error('Failed to parse task update', e);
        }
      });
    },
    onStompError: (frame) => {
      console.error('STOMP error', frame);
    },
  });

  stompClient.activate();
}

export function disconnectWebSocket() {
  if (stompClient) {
    stompClient.deactivate();
    stompClient = null;
  }
  taskUpdateHandler = null;
}