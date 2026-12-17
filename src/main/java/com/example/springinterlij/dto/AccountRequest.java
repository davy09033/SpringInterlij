package com.example.springinterlij.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record AccountRequest(
        Integer id,
        String accountName,
        BigDecimal balance
) {
}