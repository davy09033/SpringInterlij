package com.example.springinterlij.dto;

import com.example.springinterlij.entity.Customer;
import lombok.Builder;

@Builder
public record CustomerResponse(
        Long id,
        String fullName,
        String email,
        String phoneNumber
) {
    public static CustomerResponse fromCustomerEntity(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhoneNumber()
        );
    }
}