package com.example.springinterlij.dto;

import com.example.springinterlij.entity.User;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record UserResponse(
        Long id,
        String fullName,
        String email,
        String phoneNumber,
        LocalDateTime createdAt
) {
    public static UserResponse fromUserEntity(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getCreatedAt()
        );
    }
}