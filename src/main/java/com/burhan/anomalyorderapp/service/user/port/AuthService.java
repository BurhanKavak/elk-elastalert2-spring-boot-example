package com.burhan.anomalyorderapp.service.user.port;

import com.burhan.anomalyorderapp.domain.dto.request.LoginRequest;
import com.burhan.anomalyorderapp.domain.dto.request.RegisterRequest;

public interface AuthService {
    void register(RegisterRequest request);
    String login(LoginRequest request);
}
