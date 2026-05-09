package com.primetrade.taskmanagement.service;

import com.primetrade.taskmanagement.dto.PageResponseDto;
import com.primetrade.taskmanagement.dto.UserDto;

import java.util.Map;

public interface AdminService {
    PageResponseDto<UserDto> getAllUsers(int page, int size);
    void deleteUser(Long userId);
    void deleteTaskGlobally(Long taskId);
    Map<String, Long> getPlatformAnalytics();
}
