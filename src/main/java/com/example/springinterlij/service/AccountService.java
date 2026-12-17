package com.example.springinterlij.service;

import org.springframework.stereotype.Service;
import com.example.springinterlij.dto.AccountRequest;
import com.example.springinterlij.dto.AccountResponse;
import com.example.springinterlij.entity.Account;
import com.example.springinterlij.repository.AccountRepository;

import java.util.List;

@Service
//@RequiredArgsConstructor
public interface AccountService {
    AccountResponse saveAccount(AccountRequest request);

    List<AccountResponse> getAll();

    AccountResponse getAccountById(Integer id);

    AccountResponse updatedAccount(Integer id, AccountRequest request);

    void deletedAccount(Integer id);

}


