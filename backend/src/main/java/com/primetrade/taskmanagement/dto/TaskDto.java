package com.primetrade.taskmanagement.dto;

import com.primetrade.taskmanagement.entity.TaskPriority;
import com.primetrade.taskmanagement.entity.TaskStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
