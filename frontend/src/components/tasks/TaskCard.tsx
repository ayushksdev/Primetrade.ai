import React from 'react';
import type { Task } from '../../types';
import { Calendar, AlertCircle } from 'lucide-react';
import { cn } from '../../utils/cn';

interface TaskCardProps {
  task: Task;
  onStatusChange: (id: number, status: Task['status']) => void;
  onDelete: (id: number) => void;
}

export const TaskCard: React.FC<TaskCardProps> = ({ task, onStatusChange, onDelete }) => {
  const statusColors = {
    PENDING: 'bg-yellow-500/10 text-yellow-500 border-yellow-500/20',
    IN_PROGRESS: 'bg-blue-500/10 text-blue-500 border-blue-500/20',
    COMPLETED: 'bg-green-500/10 text-green-500 border-green-500/20',
  };

  const priorityColors = {
    LOW: 'text-slate-400',
    MEDIUM: 'text-yellow-400',
    HIGH: 'text-red-400',
  };

  return (
    <div className="bg-slate-800/50 border border-slate-700/50 rounded-xl p-5 hover:bg-slate-800 transition-colors group relative">
      <div className="flex justify-between items-start mb-3">
        <h3 className="font-semibold text-lg text-white group-hover:text-indigo-400 transition-colors">
          {task.title}
        </h3>
        <select
          value={task.status}
          onChange={(e) => onStatusChange(task.id, e.target.value as Task['status'])}
          className={cn(
            'text-xs px-2.5 py-1 rounded-full border outline-none appearance-none cursor-pointer',
            statusColors[task.status]
          )}
        >
          <option value="PENDING" className="bg-slate-800">Pending</option>
          <option value="IN_PROGRESS" className="bg-slate-800">In Progress</option>
          <option value="COMPLETED" className="bg-slate-800">Completed</option>
        </select>
      </div>
      
      <p className="text-slate-400 text-sm mb-4 line-clamp-2">{task.description}</p>
      
      <div className="flex items-center justify-between mt-auto pt-4 border-t border-slate-700/50">
        <div className="flex items-center space-x-4 text-xs">
          <div className="flex items-center space-x-1 text-slate-400">
            <AlertCircle className={cn("h-4 w-4", priorityColors[task.priority])} />
            <span className="capitalize">{task.priority.toLowerCase()}</span>
          </div>
          {task.dueDate && (
            <div className="flex items-center space-x-1 text-slate-400">
              <Calendar className="h-4 w-4" />
              <span>{new Date(task.dueDate).toLocaleDateString()}</span>
            </div>
          )}
        </div>
        
        <button
          onClick={() => onDelete(task.id)}
          className="text-slate-500 hover:text-red-400 transition-colors text-sm opacity-0 group-hover:opacity-100"
        >
          Delete
        </button>
      </div>
    </div>
  );
};
