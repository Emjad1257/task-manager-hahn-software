package com.hahn.taskmanager.api.mapper;

import com.hahn.taskmanager.api.dto.UserDto;
import com.hahn.taskmanager.domain.user.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDto toDto(User user) {
        if (user == null) return null;

        return new UserDto(
                user.getId(),
                user.getEmail()
        );
    }
}
