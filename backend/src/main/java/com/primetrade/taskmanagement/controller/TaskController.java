package com.primetrade.taskmanagement.controller;

import com.primetrade.taskmanagement.dto.*;
import com.primetrade.taskmanagement.entity.TaskStatus;
import com.primetrade.taskmanagement.security.UserDetailsImpl;
import com.primetrade.taskmanagement.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tasks")
@Tag(name = "Task Management", description = "Endpoints for CRUD operations on Tasks")
public class TaskController {

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    @Operation(summary = "Create a new task")
    public ResponseEntity<ApiResponse<TaskDto>> createTask(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @Valid @RequestBody TaskCreateDto taskCreateDto) {
        TaskDto createdTask = taskService.createTask(userDetails.getId(), taskCreateDto);
        return new ResponseEntity<>(ApiResponse.success("Task created successfully", createdTask), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all tasks for the logged in user with pagination")
    public ResponseEntity<ApiResponse<PageResponseDto<TaskDto>>> getAllTasks(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "createdAt", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "desc", required = false) String sortDir) {
        
        PageResponseDto<TaskDto> tasks = taskService.getUserTasks(userDetails.getId(), pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.ok(ApiResponse.success(tasks));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a task by its ID")
    public ResponseEntity<ApiResponse<TaskDto>> getTaskById(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable(name = "id") Long id) {
        TaskDto task = taskService.getTaskById(userDetails.getId(), id);
        return ResponseEntity.ok(ApiResponse.success(task));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing task")
    public ResponseEntity<ApiResponse<TaskDto>> updateTask(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable(name = "id") Long id,
            @Valid @RequestBody TaskUpdateDto taskUpdateDto) {
        TaskDto updatedTask = taskService.updateTask(userDetails.getId(), id, taskUpdateDto);
        return ResponseEntity.ok(ApiResponse.success("Task updated successfully", updatedTask));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a task")
    public ResponseEntity<ApiResponse<String>> deleteTask(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable(name = "id") Long id) {
        taskService.deleteTask(userDetails.getId(), id);
        return ResponseEntity.ok(ApiResponse.success("Task deleted successfully", null));
    }

    @GetMapping("/search")
    @Operation(summary = "Search tasks by title")
    public ResponseEntity<ApiResponse<PageResponseDto<TaskDto>>> searchTasks(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestParam(value = "title") String title,
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize) {
        PageResponseDto<TaskDto> tasks = taskService.searchUserTasksByTitle(userDetails.getId(), title, pageNo, pageSize);
        return ResponseEntity.ok(ApiResponse.success(tasks));
    }

    @GetMapping("/status")
    @Operation(summary = "Filter tasks by status")
    public ResponseEntity<ApiResponse<PageResponseDto<TaskDto>>> getTasksByStatus(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestParam(value = "status") TaskStatus status,
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize) {
        PageResponseDto<TaskDto> tasks = taskService.getUserTasksByStatus(userDetails.getId(), status, pageNo, pageSize);
        return ResponseEntity.ok(ApiResponse.success(tasks));
    }
}
