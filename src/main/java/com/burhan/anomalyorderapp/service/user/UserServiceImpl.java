package com.burhan.anomalyorderapp.service.user;

import com.burhan.anomalyorderapp.domain.dto.response.UserResponse;
import com.burhan.anomalyorderapp.domain.exception.UserNotFoundException;
import com.burhan.anomalyorderapp.domain.mapper.UserMapper;
import com.burhan.anomalyorderapp.domain.model.User;
import com.burhan.anomalyorderapp.repository.UserRepository;
import com.burhan.anomalyorderapp.service.user.port.UserCommandService;
import com.burhan.anomalyorderapp.service.user.port.UserQueryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserQueryService, UserCommandService {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public void lockUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> UserNotFoundException.withUsername(username));
        user.setLocked(true);
        userRepository.save(user);
        logger.error("User account locked - username: {}", username);
    }

    @Override
    public void unlockUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> UserNotFoundException.withUsername(username));
        user.setLocked(false);
        user.setFailedLoginAttempts(0);
        user.setLastFailedLogin(null);
        user.setLockedTime(null);
        userRepository.save(user);
        logger.info("User account unlocked - username: {}", username);
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return userMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }
}
