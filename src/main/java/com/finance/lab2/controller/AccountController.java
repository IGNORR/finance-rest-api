package com.finance.lab2.controller;

import com.finance.lab2.dto.AccountRequestDTO;
import com.finance.lab2.dto.AccountResponseDTO;
import com.finance.lab2.model.Account;
import com.finance.lab2.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<AccountResponseDTO> getById(@PathVariable Long id) {
        return accountService.getAccountById(id)
                .map(account -> ResponseEntity.ok(mapToResponseDTO(account)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponseDTO create(@Valid @RequestBody AccountRequestDTO requestDTO) {
        Account account = new Account();
        account.setAccountNumber(requestDTO.getAccountNumber());
        account.setBalance(requestDTO.getBalance());
        account.setCurrency(requestDTO.getCurrency());

        Account savedAccount = accountService.createAccount(account);

        return mapToResponseDTO(savedAccount);
    }

    private AccountResponseDTO mapToResponseDTO(Account account) {
        AccountResponseDTO dto = new AccountResponseDTO();
        dto.setId(account.getId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setBalance(account.getBalance());
        dto.setCurrency(account.getCurrency());
        return dto;
    }
}