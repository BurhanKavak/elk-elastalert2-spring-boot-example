package com.burhan.anomalyorderapp.service.user.port;

public interface UserCommandService {
    void lockUser(String username);
    void unlockUser(String username);
}
