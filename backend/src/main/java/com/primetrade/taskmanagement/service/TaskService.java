package com.primetrade.taskmanagement.service;

import com.primetrade.taskmanagement.dto.PageResponseDto;
import com.primetrade.taskmanagement.dto.TaskCreateDto;
import com.primetrade.taskmanagement.dto.TaskDto;
import com.primetrade.taskmanagement.dto.TaskUpdateDto;
import com.primetrade.taskmanagement.entity.TaskStatus;

public interface TaskService {
    TaskDto createTask(Long userId, TaskCreateDto taskCreateDto);
    TaskDto updateTask(Long userId, Long taskId, TaskUpdateDto taskUpdateDto);
    void deleteTask(Long userId, Long taskId);
    TaskDto getTaskById(Long userId, Long taskId);
    PageResponseDto<TaskDto> getUserTasks(Long userId, int page, int size, String sortBy, String sortDir);
    PageResponseDto<TaskDto> searchUserTasksByTitle(Long userId, String title, int page, int size);
    PageResponseDto<TaskDto> getUserTasksByStatus(Long userId, TaskStatus status, int page, int size);
}
