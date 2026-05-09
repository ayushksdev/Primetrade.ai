package com.primetrade.taskmanagement.controller;

import com.primetrade.taskmanagement.dto.ApiResponse;
import com.primetrade.taskmanagement.dto.PageResponseDto;
import com.primetrade.taskmanagement.dto.UserDto;
import com.primetrade.taskmanagement.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasRole('ROLE_ADMIN')")
@Tag(name = "Admin Operations", description = "Endpoints restricted to Admins")
public class AdminController {

    private final AdminService adminService;

    @Autowired
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    @Operation(summary = "Get all users (Admin only)")
    public ResponseEntity<ApiResponse<PageResponseDto<UserDto>>> getAllUsers(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize) {
        PageResponseDto<UserDto> users = adminService.getAllUsers(pageNo, pageSize);
        return ResponseEntity.ok(ApiResponse.success(users));
    }

    @DeleteMapping("/users/{id}")
    @Operation(summary = "Delete a user (Admin only)")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable(name = "id") Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully", null));
    }

    @DeleteMapping("/tasks/{id}")
    @Operation(summary = "Delete any task (Admin only)")
    public ResponseEntity<ApiResponse<String>> deleteTaskGlobally(@PathVariable(name = "id") Long id) {
        adminService.deleteTaskGlobally(id);
        return ResponseEntity.ok(ApiResponse.success("Task deleted successfully by Admin", null));
    }

    @GetMapping("/analytics")
    @Operation(summary = "Get platform analytics (Admin only)")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getPlatformAnalytics() {
        Map<String, Long> analytics = adminService.getPlatformAnalytics();
        return ResponseEntity.ok(ApiResponse.success(analytics));
    }
}
