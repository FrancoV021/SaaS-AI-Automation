import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useAgents } from '../hooks/useAgents';
import { useTasks } from '../hooks/useTasks';
import { useChat } from '../hooks/useChat';
import { useToast } from '../components/ui/toast';
import { EmptyState } from '../components/ui/empty-state';
import { Card, CardContent } from '../components/ui/card';
import { Button } from '../components/ui/button';
import { Input } from '../components/ui/input';
import { Textarea } from '../components/ui/textarea';
import type { Agent, Task, TaskStatus } from '../types';
import { Trash2, Loader2 } from 'lucide-react';

function AgentList({ selectedId, onSelect }: { selectedId: number | null; onSelect: (id: number) => void }) {
  const { agents, createAgent, deleteAgent, isLoading } = useAgents();
  const { showToast } = useToast();
  const [name, setName] = useState('');
  const [goal, setGoal] = useState('');
  const [isCreating, setIsCreating] = useState(false);
  const [deletingId, setDeletingId] = useState<number | null>(null);

  const handleCreate = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!name.trim()) return;
    setIsCreating(true);
    try {
      await createAgent(name, goal);
      setName('');
      setGoal('');
      showToast('Agent created!', 'success');
    } catch {
      showToast('Failed to create agent', 'error');
    } finally {
      setIsCreating(false);
    }
  };

  const handleDelete = async (e: React.MouseEvent, agent: Agent) => {
    e.stopPropagation();
    if (!confirm(`Delete "${agent.name}" and all its tasks?`)) return;
    setDeletingId(agent.id);
    try {
      await deleteAgent(agent.id);
      showToast('Agent deleted', 'success');
      if (selectedId === agent.id) {
        onSelect(0 as unknown as number);
      }
    } catch {
      showToast('Failed to delete agent', 'error');
    } finally {
      setDeletingId(null);
    }
  };

  return (
    <div className="flex-1 min-w-0">
      <h2 className="text-lg font-semibold mb-4 text-gray-200">Agents</h2>
      <Card>
        <CardContent className="p-4">
          <form onSubmit={handleCreate} className="space-y-4">
            <div>
              <Input
                placeholder="Agent name"
                value={name}
                onChange={(e) => setName(e.target.value)}
                disabled={isCreating}
              />
            </div>
            <div>
              <Textarea
                placeholder="Agent goal (what should this agent do?)"
                value={goal}
                onChange={(e) => setGoal(e.target.value)}
                disabled={isCreating}
                rows={2}
              />
            </div>
            <Button className="w-full" type="submit" disabled={isCreating || !name.trim()}>
              {isCreating ? 'Creating...' : 'Create Agent'}
            </Button>
          </form>
        </CardContent>
      </Card>
      
      <div className="mt-4 space-y-2">
        {isLoading ? (
          <div className="text-center py-8 text-gray-500">Loading agents...</div>
        ) : agents.length === 0 ? (
          <EmptyState
            title="No agents yet"
            description="Create your first agent to get started with AI automation."
          />
        ) : (
          agents.map((agent: Agent) => (
            <Card 
              key={agent.id}
              className={`cursor-pointer transition-all hover:ring-2 hover:ring-blue-500 ${
                selectedId === agent.id ? 'ring-2 ring-blue-500' : ''
              }`}
              onClick={() => onSelect(agent.id)}
            >
              <CardContent className="p-4">
                <div className="flex items-start justify-between gap-2">
                  <div className="font-medium text-gray-100">{agent.name}</div>
                  <Button
                    variant="ghost"
                    size="sm"
                    className="h-6 w-6 p-0 text-gray-500 hover:text-red-400"
                    onClick={(e) => handleDelete(e, agent)}
                    disabled={deletingId === agent.id}
                  >
                    {deletingId === agent.id ? (
                      <Loader2 className="h-4 w-4 animate-spin" />
                    ) : (
                      <Trash2 className="h-4 w-4" />
                    )}
                  </Button>
                </div>
                <div className="text-sm text-gray-400 mt-1 line-clamp-2">{agent.goal}</div>
              </CardContent>
            </Card>
          ))
        )}
      </div>
    </div>
  );
}

function TaskList({ agentId }: { agentId: number | null }) {
  const { tasks, createTask, deleteTask, isLoading } = useTasks(agentId);
  const { showToast } = useToast();
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [isCreating, setIsCreating] = useState(false);
  const [deletingTaskId, setDeletingTaskId] = useState<number | null>(null);

  const handleCreate = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!title.trim()) return;
    setIsCreating(true);
    try {
      await createTask(title, description);
      setTitle('');
      setDescription('');
      showToast('Task created! Processing...', 'success');
    } catch {
      showToast('Failed to create task', 'error');
    } finally {
      setIsCreating(false);
    }
  };

  const handleDelete = async (e: React.MouseEvent, taskId: number) => {
    e.stopPropagation();
    if (!confirm('Delete this task?')) return;
    setDeletingTaskId(taskId);
    try {
      await deleteTask(taskId);
      showToast('Task deleted', 'success');
    } catch {
      showToast('Failed to delete task', 'error');
    } finally {
      setDeletingTaskId(null);
    }
  };

  const getStatusColor = (status: TaskStatus): string => {
    switch (status) {
      case 'COMPLETED': return 'bg-green-900 text-green-300';
      case 'FAILED': return 'bg-red-900 text-red-300';
      case 'RUNNING': return 'bg-yellow-900 text-yellow-300';
      default: return 'bg-gray-700 text-gray-400';
    }
  };

  return (
    <div className="flex-1 min-w-0">
      <h2 className="text-lg font-semibold mb-4 text-gray-200">Tasks</h2>
      {agentId ? (
        <>
          <Card>
            <CardContent className="p-4">
              <form onSubmit={handleCreate} className="space-y-4">
                <div>
                  <Input
                    placeholder="Task title"
                    value={title}
                    onChange={(e) => setTitle(e.target.value)}
                    disabled={isCreating}
                  />
                </div>
                <div>
                  <Textarea
                    placeholder="Task description (optional)"
                    value={description}
                    onChange={(e) => setDescription(e.target.value)}
                    disabled={isCreating}
                    rows={2}
                  />
                </div>
                <Button className="w-full" type="submit" disabled={isCreating || !title.trim()}>
                  {isCreating ? 'Creating...' : 'Create Task'}
                </Button>
              </form>
            </CardContent>
          </Card>
          
          <div className="mt-4 space-y-2">
            {isLoading ? (
              <div className="text-center py-8 text-gray-500">Loading tasks...</div>
            ) : tasks.length === 0 ? (
              <EmptyState
                title="No tasks yet"
                description="Create a task and the AI will process it automatically."
              />
            ) : (
              tasks.map((task: Task) => (
                <Card key={task.id} className="overflow-hidden">
                  <CardContent className="p-4">
                    <div className="flex items-start justify-between gap-2">
                      <div className="font-medium text-gray-100">{task.title}</div>
                      <div className="flex items-center gap-2">
                        <Button
                          variant="ghost"
                          size="sm"
                          className="h-6 w-6 p-0 text-gray-500 hover:text-red-400"
                          onClick={(e) => handleDelete(e, task.id)}
                          disabled={deletingTaskId === task.id}
                        >
                          <span className="flex items-center justify-center">
                            {deletingTaskId === task.id ? (
                              <Loader2 className="h-4 w-4 animate-spin" />
                            ) : (
                              <Trash2 className="h-4 w-4" />
                            )}
                          </span>
                        </Button>
                        <span className={`text-xs px-2 py-1 rounded-full ${getStatusColor(task.status)}`}>
                          {task.status}
                        </span>
                      </div>
                    </div>
                    {task.description && (
                      <div className="text-sm text-gray-400 mt-1">{task.description}</div>
                    )}
                    {task.result && (
                      <div className="mt-3 p-3 bg-gray-900 rounded text-sm text-gray-300 max-h-48 overflow-y-auto">
                        {task.result}
                      </div>
                    )}
                    <div className="text-xs text-gray-500 mt-2">
                      {task.executionSteps?.length || 0} steps • {task.completedAt ? 'Completed' : 'Processing...'}
                    </div>
                  </CardContent>
                </Card>
              ))
            )}
          </div>
        </>
      ) : (
        <EmptyState
          title="Select an agent"
          description="Choose an agent from the list to view and create tasks."
        />
      )}
    </div>
  );
}

function ChatWidget() {
  const { messages, sendMessage, isLoading } = useChat();
  const { showToast } = useToast();
  const [input, setInput] = useState('');

  const handleSend = async () => {
    if (!input.trim() || isLoading) return;
    try {
      await sendMessage(input);
      setInput('');
    } catch {
      showToast('Failed to send message', 'error');
    }
  };

  return (
    <div className="flex-1 min-w-0">
      <h2 className="text-lg font-semibold mb-4 text-gray-200">Chat</h2>
      <Card className="flex flex-col h-[500px]">
        <CardContent className="flex-1 flex flex-col p-4 overflow-hidden">
          <div className="flex-1 overflow-y-auto space-y-4">
            {messages.length === 0 ? (
              <EmptyState
                title="No messages yet"
                description="Start a conversation with the AI assistant."
              />
            ) : (
              messages.map((msg) => (
                <div key={msg.id} className="space-y-3">
                  <div className="flex justify-end">
                    <div className="bg-blue-600 rounded-lg px-4 py-2 max-w-[80%]">
                      <div className="text-sm text-white">{msg.userMessage}</div>
                    </div>
                  </div>
                  <div className="flex justify-start">
                    <div className="bg-gray-800 rounded-lg px-4 py-2 max-w-[80%]">
                      <div className="text-xs text-gray-400 mb-1">AI</div>
                      <div className="text-sm text-gray-200 whitespace-pre-wrap">{msg.aiResponse}</div>
                    </div>
                  </div>
                </div>
              ))
            )}
            {isLoading && (
              <div className="flex justify-start">
                <div className="bg-gray-800 rounded-lg px-4 py-3">
                  <div className="flex items-center gap-2 text-gray-400">
                    <Loader2 className="h-4 w-4 animate-spin" />
                    <span className="text-sm">AI is thinking...</span>
                  </div>
                </div>
              </div>
            )}
          </div>
          <div className="flex gap-2 mt-4">
            <Input
              placeholder="Type a message..."
              value={input}
              onChange={(e) => setInput(e.target.value)}
              onKeyDown={(e) => e.key === 'Enter' && !e.shiftKey && (e.preventDefault(), handleSend())}
              disabled={isLoading}
            />
            <Button onClick={handleSend} disabled={isLoading || !input.trim()}>
              {isLoading ? <Loader2 className="h-4 w-4 animate-spin" /> : 'Send'}
            </Button>
          </div>
        </CardContent>
      </Card>
    </div>
  );
}

export function Dashboard() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const [selectedAgentId, setSelectedAgentId] = useState<number | null>(null);

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <div className="min-h-screen bg-gray-950 text-gray-100">
      <header className="border-b border-gray-800 bg-gray-900/50 backdrop-blur sticky top-0 z-10">
        <div className="container mx-auto px-4 py-4 flex items-center justify-between">
          <h1 className="text-xl font-bold">SaaS AI Automation</h1>
          <div className="flex items-center gap-4">
            <span className="text-sm text-gray-400">{user?.email}</span>
            <Button variant="ghost" size="sm" onClick={handleLogout}>
              Logout
            </Button>
          </div>
        </div>
      </header>
      <main className="container mx-auto px-4 py-8">
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          <AgentList selectedId={selectedAgentId} onSelect={setSelectedAgentId} />
          <TaskList agentId={selectedAgentId} />
          <ChatWidget />
        </div>
      </main>
    </div>
  );
}
