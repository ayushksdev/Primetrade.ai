package com.primetrade.taskmanagement.service.impl;

import com.primetrade.taskmanagement.dto.PageResponseDto;
import com.primetrade.taskmanagement.dto.TaskCreateDto;
import com.primetrade.taskmanagement.dto.TaskDto;
import com.primetrade.taskmanagement.dto.TaskUpdateDto;
import com.primetrade.taskmanagement.entity.Task;
import com.primetrade.taskmanagement.entity.TaskStatus;
import com.primetrade.taskmanagement.entity.User;
import com.primetrade.taskmanagement.exception.BadRequestException;
import com.primetrade.taskmanagement.exception.ResourceNotFoundException;
import com.primetrade.taskmanagement.mapper.TaskMapper;
import com.primetrade.taskmanagement.repository.TaskRepository;
import com.primetrade.taskmanagement.repository.UserRepository;
import com.primetrade.taskmanagement.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskMapper taskMapper;

    @Autowired
    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskDto createTask(Long userId, TaskCreateDto taskCreateDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Task task = taskMapper.toEntity(taskCreateDto);
        task.setUser(user);

        Task savedTask = taskRepository.save(task);
        return taskMapper.toDto(savedTask);
    }

    @Override
    public TaskDto updateTask(Long userId, Long taskId, TaskUpdateDto taskUpdateDto) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if (!task.getUser().getId().equals(userId)) {
            throw new BadRequestException("You do not have permission to update this task");
        }

        taskMapper.updateEntityFromDto(taskUpdateDto, task);
        Task updatedTask = taskRepository.save(task);
        return taskMapper.toDto(updatedTask);
    }

    @Override
    public void deleteTask(Long userId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if (!task.getUser().getId().equals(userId)) {
            throw new BadRequestException("You do not have permission to delete this task");
        }

        taskRepository.delete(task);
    }

    @Override
    public TaskDto getTaskById(Long userId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if (!task.getUser().getId().equals(userId)) {
            throw new BadRequestException("You do not have permission to view this task");
        }

        return taskMapper.toDto(task);
    }

    @Override
    public PageResponseDto<TaskDto> getUserTasks(Long userId, int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Task> tasks = taskRepository.findByUserId(userId, pageable);

        return buildPageResponse(tasks);
    }

    @Override
    public PageResponseDto<TaskDto> searchUserTasksByTitle(Long userId, String title, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Task> tasks = taskRepository.findByUserIdAndTitleContainingIgnoreCase(userId, title, pageable);
        return buildPageResponse(tasks);
    }

    @Override
    public PageResponseDto<TaskDto> getUserTasksByStatus(Long userId, TaskStatus status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Task> tasks = taskRepository.findByUserIdAndStatus(userId, status, pageable);
        return buildPageResponse(tasks);
    }

    private PageResponseDto<TaskDto> buildPageResponse(Page<Task> tasks) {
        List<TaskDto> content = tasks.getContent().stream()
                .map(taskMapper::toDto)
                .collect(Collectors.toList());

        return PageResponseDto.<TaskDto>builder()
                .content(content)
                .pageNo(tasks.getNumber())
                .pageSize(tasks.getSize())
                .totalElements(tasks.getTotalElements())
                .totalPages(tasks.getTotalPages())
                .last(tasks.isLast())
                .build();
    }
}
