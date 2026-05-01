package com.lab4.account_service.controller;

import com.lab4.account_service.dto.AccountRequestDTO;
import com.lab4.account_service.dto.AccountResponseDTO;
import com.lab4.account_service.model.Account;
import com.lab4.account_service.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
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
        Account saved = accountService.createAccount(
                requestDTO.getAccountNumber(),
                requestDTO.getBalance(),
                requestDTO.getCurrency(),
                requestDTO.getUserId()
        );
        return mapToResponseDTO(saved);
    }

    @PutMapping("/{id}")
    public AccountResponseDTO update(@PathVariable Long id, @Valid @RequestBody AccountRequestDTO requestDTO) {
        Account updated = accountService.updateAccount(id, requestDTO.getAccountNumber(), requestDTO.getBalance());
        return mapToResponseDTO(updated);
    }

    @PutMapping("/{id}/balance")
    public AccountResponseDTO updateBalance(@PathVariable Long id, @RequestBody Map<String, Double> body) {
        Account updated = accountService.updateBalance(id, body.get("balance"));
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