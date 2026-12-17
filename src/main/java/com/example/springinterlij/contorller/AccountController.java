package com.example.springinterlij.contorller;

import com.example.springinterlij.dto.AccountRequest;
import com.example.springinterlij.dto.AccountResponse;
import com.example.springinterlij.entity.Account;
import com.example.springinterlij.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public AccountResponse crateAccount(@RequestBody AccountRequest accountRequest) {
        return accountService.saveAccount(accountRequest);
    }

    @GetMapping
    public List<AccountResponse> getAll() {
        return accountService.getAll();
    }

    @GetMapping("/{id}")
    public AccountResponse findById(@PathVariable Integer id) {
        return accountService.getAccountById(id);
    }

    @PutMapping("/{id}")
    public AccountResponse updatedAccount(@PathVariable Integer id, @RequestBody AccountRequest account){
        return accountService.updatedAccount(id, account);
    }

    @DeleteMapping("/{id}")
    public String deletedAccount(@PathVariable Integer id){
        accountService.deletedAccount(id);
        return "Deleted success";
    }




}
