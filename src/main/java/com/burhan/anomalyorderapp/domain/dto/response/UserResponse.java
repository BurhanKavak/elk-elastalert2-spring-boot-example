package com.burhan.anomalyorderapp.domain.dto.response;

public record UserResponse(
        Long id,
        String username,
        String email,
        boolean accountNonLocked
) {}
