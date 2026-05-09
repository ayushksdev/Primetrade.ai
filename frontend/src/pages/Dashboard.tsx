import { useState, useEffect } from 'react';
import apiClient from '../api/apiClient';
import type { Task, TaskCreateDto } from '../types';
import { TaskCard } from '../components/tasks/TaskCard';
import { Button } from '../components/ui/Button';
import { Input } from '../components/ui/Input';
import { Plus, List } from 'lucide-react';
import { toast } from 'sonner';

export const Dashboard = () => {
  const [tasks, setTasks] = useState<Task[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [isCreating, setIsCreating] = useState(false);
  const [newTask, setNewTask] = useState<TaskCreateDto>({
    title: '',
    description: '',
    priority: 'MEDIUM',
    dueDate: '',
  });

  const fetchTasks = async () => {
    try {
      const response = await apiClient.get('/tasks');
      setTasks(response.data.content);
    } catch (error) {
      toast.error('Failed to load tasks');
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    fetchTasks();
  }, []);

  const handleCreateTask = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await apiClient.post('/tasks', newTask);
      toast.success('Task created successfully');
      setIsCreating(false);
      setNewTask({ title: '', description: '', priority: 'MEDIUM', dueDate: '' });
      fetchTasks();
    } catch (error) {
      toast.error('Failed to create task');
    }
  };

  const handleStatusChange = async (id: number, status: Task['status']) => {
    try {
      await apiClient.put(`/tasks/${id}`, { status });
      toast.success('Task status updated');
      fetchTasks();
    } catch (error) {
      toast.error('Failed to update task');
    }
  };

  const handleDelete = async (id: number) => {
    if (!window.confirm('Are you sure you want to delete this task?')) return;
    try {
      await apiClient.delete(`/tasks/${id}`);
      toast.success('Task deleted');
      fetchTasks();
    } catch (error) {
      toast.error('Failed to delete task');
    }
  };

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
        <div>
          <h1 className="text-3xl font-bold text-white tracking-tight">My Tasks</h1>
          <p className="text-slate-400 mt-1">Manage and track your daily priorities.</p>
        </div>
        <Button onClick={() => setIsCreating(!isCreating)} className="flex items-center gap-2">
          <Plus className="h-4 w-4" />
          {isCreating ? 'Cancel' : 'New Task'}
        </Button>
      </div>

      {isCreating && (
        <div className="bg-slate-800/50 p-6 rounded-xl border border-slate-700/50 mb-8 animate-in fade-in slide-in-from-top-4">
          <form onSubmit={handleCreateTask} className="space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <Input
                label="Title"
                required
                value={newTask.title}
                onChange={(e) => setNewTask({ ...newTask, title: e.target.value })}
                placeholder="Task title"
              />
              <div className="space-y-1.5">
                <label className="block text-sm font-medium text-slate-300">Priority</label>
                <select
                  value={newTask.priority}
                  onChange={(e) => setNewTask({ ...newTask, priority: e.target.value as any })}
                  className="flex h-10 w-full rounded-md border border-slate-700 bg-slate-800/50 px-3 py-2 text-sm text-slate-100 focus:outline-none focus:ring-2 focus:ring-indigo-500"
                >
                  <option value="LOW">Low</option>
                  <option value="MEDIUM">Medium</option>
                  <option value="HIGH">High</option>
                </select>
              </div>
            </div>
            <div className="space-y-1.5">
              <label className="block text-sm font-medium text-slate-300">Description</label>
              <textarea
                required
                value={newTask.description}
                onChange={(e) => setNewTask({ ...newTask, description: e.target.value })}
                className="flex min-h-[80px] w-full rounded-md border border-slate-700 bg-slate-800/50 px-3 py-2 text-sm text-slate-100 placeholder:text-slate-500 focus:outline-none focus:ring-2 focus:ring-indigo-500"
                placeholder="Task description..."
              />
            </div>
            <div className="flex justify-end">
              <Button type="submit">Save Task</Button>
            </div>
          </form>
        </div>
      )}

      {isLoading ? (
        <div className="flex justify-center py-12">
          <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-indigo-500"></div>
        </div>
      ) : tasks.length === 0 ? (
        <div className="text-center py-12 bg-slate-800/30 rounded-xl border border-slate-700/30 border-dashed">
          <div className="bg-slate-800/50 h-12 w-12 rounded-full flex items-center justify-center mx-auto mb-4">
            <List className="h-6 w-6 text-slate-400" />
          </div>
          <h3 className="text-lg font-medium text-white mb-1">No tasks yet</h3>
          <p className="text-slate-400 mb-4">Create a task to get started.</p>
          <Button onClick={() => setIsCreating(true)} variant="secondary" size="sm">
            Create your first task
          </Button>
        </div>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
          {tasks.map((task) => (
            <TaskCard
              key={task.id}
              task={task}
              onStatusChange={handleStatusChange}
              onDelete={handleDelete}
            />
          ))}
        </div>
      )}
    </div>
  );
};
