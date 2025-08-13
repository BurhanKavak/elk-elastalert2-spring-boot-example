package com.burhan.anomalyorderapp.service.user;

import com.burhan.anomalyorderapp.domain.dto.request.LoginRequest;
import com.burhan.anomalyorderapp.domain.dto.request.RegisterRequest;
import com.burhan.anomalyorderapp.domain.exception.AccountLockedException;
import com.burhan.anomalyorderapp.domain.exception.InvalidCredentialsException;
import com.burhan.anomalyorderapp.domain.exception.UserAlreadyExistsException;
import com.burhan.anomalyorderapp.domain.exception.UserNotFoundException;
import com.burhan.anomalyorderapp.domain.model.User;
import com.burhan.anomalyorderapp.repository.UserRepository;
import com.burhan.anomalyorderapp.service.user.port.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private static final int MAX_FAILED_ATTEMPTS = 3;

    public AuthServiceImpl(UserRepository userRepository,
                         PasswordEncoder passwordEncoder,
                         AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public void register(RegisterRequest request) {
        if (userRepository.findByUsername(request.username()).isPresent()) {
            logger.warn("Registration attempt with existing username: {}", request.username());
            throw UserAlreadyExistsException.withUsername(request.username());
        }

        User user = new User(
                request.username(),
                passwordEncoder.encode(request.password()),
                request.email()
        );

        userRepository.save(user);
        logger.info("User registered successfully - username: {}, email: {}", user.getUsername(), user.getEmail());
    }

    @Override
    public String login(LoginRequest request) {
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> {
                    logger.error("Login attempt with non-existent username: {}", request.username());
                    return UserNotFoundException.withUsername(request.username());
                });

        if (user.isLocked()) {
            logger.error("Login attempt on locked account - username: {}", request.username());
            throw AccountLockedException.forUsername(request.username());
        }

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.username(), request.password())
            );

            if (authentication.isAuthenticated()) {
                // Reset failed attempts on successful login
                user.setFailedLoginAttempts(0);
                user.setLastFailedLogin(null);
                userRepository.save(user);
                logger.info("User logged in successfully - username: {}", user.getUsername());
                return "Login successful";
            }

            throw new InvalidCredentialsException();
        } catch (AuthenticationException e) {
            handleFailedLogin(user);
            throw new InvalidCredentialsException();
        }
    }

    private void handleFailedLogin(User user) {
        user.setFailedLoginAttempts(user.getFailedLoginAttempts() + 1);
        user.setLastFailedLogin(LocalDateTime.now());

        logger.error("Failed login attempt - username: {}, attempt: {}", 
                    user.getUsername(), user.getFailedLoginAttempts());

        if (user.getFailedLoginAttempts() >= MAX_FAILED_ATTEMPTS) {
            user.setLocked(true);
            user.setLockedTime(LocalDateTime.now());
            logger.error("Account locked due to multiple failed attempts - username: {}", user.getUsername());
        }

        userRepository.save(user);
    }
}
