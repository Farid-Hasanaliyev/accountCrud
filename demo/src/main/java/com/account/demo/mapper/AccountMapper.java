package com.account.demo.mapper;

import com.account.demo.dto.request.AccountCreateRequest;
import com.account.demo.dto.request.AccountUpdateRequest;
import com.account.demo.dto.response.AccountResponse;
import com.account.demo.entity.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public Account toEntity(AccountCreateRequest request) {
        Account account = new Account();
        account.setAccountNumber(request.getAccountNumber());
        account.setOwnerName(request.getOwnerName());
        account.setEmail(request.getEmail());
//        account.setPhoneNumber(request.getPhoneNumber());
        account.setBalance(request.getBalance());
        account.setStatus(request.getStatus());
        // deleted, createdAt, updatedAt handled in entity
        return account;
    }

    public void updateEntity(AccountUpdateRequest request, Account account) {
        account.setAccountNumber(request.getAccountNumber());
        account.setOwnerName(request.getOwnerName());
        account.setEmail(request.getEmail());
//        account.setPhoneNumber(request.getPhoneNumber());
        account.setBalance(request.getBalance());
        account.setStatus(request.getStatus());
    }

    public AccountResponse toResponse(Account account) {
        AccountResponse response = new AccountResponse();
        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setOwnerName(account.getOwnerName());
        response.setEmail(account.getEmail());
//        response.setPhoneNumber(account.getPhoneNumber());
        response.setBalance(account.getBalance());
        response.setStatus(account.getStatus());
        return response;
    }
}
