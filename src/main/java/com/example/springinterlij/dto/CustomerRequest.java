package com.example.springinterlij.dto;

import lombok.Builder;

@Builder
public record CustomerRequest(
        String fullname,
        String email,
        String phoneNumber
) {
}