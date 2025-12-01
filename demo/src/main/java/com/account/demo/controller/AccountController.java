package com.account.demo.controller;

import com.account.demo.dto.request.AccountCreateRequest;
import com.account.demo.dto.request.AccountUpdateRequest;
import com.account.demo.dto.response.AccountResponse;
import com.account.demo.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@Tag(name = "Accounts", description = "Account CRUD operations")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/{id}")
    @Operation(summary = "Get account by id")
    public AccountResponse getById(@PathVariable Long id) {
        return accountService.getAccountById(id);
    }

    @GetMapping
    @Operation(summary = "Get all accounts (not deleted)")
    public List<AccountResponse> getAll() {
        return accountService.getAllAccounts();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create new account")
    public AccountResponse create(@Valid @RequestBody AccountCreateRequest request) {
        return accountService.createAccount(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update account by id")
    public AccountResponse update(@PathVariable Long id,
                                  @Valid @RequestBody AccountUpdateRequest request) {
        return accountService.updateAccount(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Soft delete account by id")
    public void delete(@PathVariable Long id) {
        accountService.softDeleteAccount(id);
    }
}
