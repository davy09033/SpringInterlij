package com.example.springinterlij.dto;

import lombok.Builder;

@Builder
public record UserRequest(
        String fullName,
        String email,
        String phoneNumber
) {
}