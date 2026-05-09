package com.primetrade.taskmanagement.mapper;

import com.primetrade.taskmanagement.dto.UserDto;
import com.primetrade.taskmanagement.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
}
