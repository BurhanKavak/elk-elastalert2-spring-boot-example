package com.burhan.anomalyorderapp.service.user.port;


import com.burhan.anomalyorderapp.domain.dto.response.UserResponse;

import java.util.List;

public interface UserQueryService {
    UserResponse getUserById(Long id);
    List<UserResponse> getAllUsers();
}
