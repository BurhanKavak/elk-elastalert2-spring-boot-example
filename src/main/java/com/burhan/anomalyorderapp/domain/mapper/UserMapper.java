package com.burhan.anomalyorderapp.domain.mapper;

import com.burhan.anomalyorderapp.domain.dto.response.UserResponse;
import com.burhan.anomalyorderapp.domain.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.isLocked()
        );
    }
}

