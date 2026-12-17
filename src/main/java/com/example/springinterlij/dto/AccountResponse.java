package com.example.springinterlij.dto;

import com.example.springinterlij.entity.Account;
import lombok.Builder;
import java.math.BigDecimal;

@Builder
public record AccountResponse(
        Integer id,
        String accountName,
        BigDecimal balance
) {
    public static AccountResponse fromEntity(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}