package com.account.demo.service;

import com.account.demo.dto.request.AccountCreateRequest;
import com.account.demo.dto.request.AccountUpdateRequest;
import com.account.demo.dto.response.AccountResponse;
import com.account.demo.entity.Account;
import com.account.demo.exception.custom.AccountNotFoundException;
import com.account.demo.mapper.AccountMapper;
import com.account.demo.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    public AccountResponse createAccount(AccountCreateRequest request) {
        Account account = accountMapper.toEntity(request);
        account.setDeleted(false);
        Account saved = accountRepository.save(account);
        return accountMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public AccountResponse getAccountById(Long id) {
        Account account = accountRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
        return accountMapper.toResponse(account);
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getAllAccounts() {
        return accountRepository.findByDeletedFalse()
                .stream()
                .map(accountMapper::toResponse)
                .toList();
    }

    public AccountResponse updateAccount(Long id, AccountUpdateRequest request) {
        Account account = accountRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        accountMapper.updateEntity(request, account);
        Account updated = accountRepository.save(account);
        return accountMapper.toResponse(updated);
    }

    public void softDeleteAccount(Long id) {
        Account account = accountRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new AccountNotFoundException(id));

        account.setDeleted(true);
        accountRepository.save(account);
    }
}
