package com.primetrade.taskmanagement.service.impl;

import com.primetrade.taskmanagement.dto.PageResponseDto;
import com.primetrade.taskmanagement.dto.UserDto;
import com.primetrade.taskmanagement.entity.User;
import com.primetrade.taskmanagement.exception.ResourceNotFoundException;
import com.primetrade.taskmanagement.mapper.UserMapper;
import com.primetrade.taskmanagement.repository.TaskRepository;
import com.primetrade.taskmanagement.repository.UserRepository;
import com.primetrade.taskmanagement.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final UserMapper userMapper;

    @Autowired
    public AdminServiceImpl(UserRepository userRepository, TaskRepository taskRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.userMapper = userMapper;
    }

    @Override
    public PageResponseDto<UserDto> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<User> users = userRepository.findAll(pageable);

        List<UserDto> content = users.getContent().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());

        return PageResponseDto.<UserDto>builder()
                .content(content)
                .pageNo(users.getNumber())
                .pageSize(users.getSize())
                .totalElements(users.getTotalElements())
                .totalPages(users.getTotalPages())
                .last(users.isLast())
                .build();
    }

    @Override
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        userRepository.delete(user);
    }

    @Override
    public void deleteTaskGlobally(Long taskId) {
        if (!taskRepository.existsById(taskId)) {
            throw new ResourceNotFoundException("Task not found");
        }
        taskRepository.deleteById(taskId);
    }

    @Override
    public Map<String, Long> getPlatformAnalytics() {
        Map<String, Long> analytics = new HashMap<>();
        analytics.put("totalUsers", userRepository.count());
        analytics.put("totalTasks", taskRepository.count());
        return analytics;
    }
}
