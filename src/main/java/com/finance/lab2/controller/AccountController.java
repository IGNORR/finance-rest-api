package com.finance.lab2.controller;

import com.finance.lab2.dto.AccountRequestDTO;
import com.finance.lab2.dto.AccountResponseDTO;
import com.finance.lab2.model.Account;
import com.finance.lab2.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<AccountResponseDTO> getAll() {
        return accountService.getAllAccounts().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public AccountResponseDTO getById(@PathVariable Long id) {
        return mapToResponseDTO(accountService.getById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponseDTO create(@Valid @RequestBody AccountRequestDTO requestDTO) {
        Account savedAccount = accountService.createAccount(
                requestDTO.getAccountNumber(),
                requestDTO.getBalance(),
                requestDTO.getCurrency(),
                requestDTO.getUserId()
        );
        return mapToResponseDTO(savedAccount);
    }

    @PutMapping("/{id}")
    public AccountResponseDTO update(@PathVariable Long id, @Valid @RequestBody AccountRequestDTO requestDTO) {
        Account updated = accountService.updateAccount(id, requestDTO.getAccountNumber(), requestDTO.getBalance());
        return mapToResponseDTO(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        accountService.deleteAccount(id);
    }

    private AccountResponseDTO mapToResponseDTO(Account account) {
        AccountResponseDTO dto = new AccountResponseDTO();
        dto.setId(account.getId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setBalance(account.getBalance());
        if (account.getCurrency() != null) dto.setCurrency(account.getCurrency().getCode());
        if (account.getUser() != null) dto.setUserId(account.getUser().getId());
        return dto;
    }
}