package com.example.springinterlij.service;

import org.springframework.stereotype.Service;
import com.example.springinterlij.dto.CustomerRequest;
import com.example.springinterlij.dto.CustomerResponse;

import java.util.List;

@Service
public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest customerRequest);

    List<CustomerResponse> getAllCustomer();

    CustomerResponse getCustomerById(Long id);

    CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest);

    void deleteCustomer(Long id);
}