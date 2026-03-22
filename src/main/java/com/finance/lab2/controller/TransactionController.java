package com.finance.lab2.controller;

import com.finance.lab2.dto.TransactionRequestDTO;
import com.finance.lab2.dto.TransactionResponseDTO;
import com.finance.lab2.model.Transaction;
import com.finance.lab2.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public List<TransactionResponseDTO> getAll() {
        return transactionService.getAllTransactions().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponseDTO> getById(@PathVariable Long id) {
        return transactionService.getTransactionById(id)
                .map(transaction -> ResponseEntity.ok(mapToResponseDTO(transaction)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponseDTO create(@Valid @RequestBody TransactionRequestDTO requestDTO) {
        Transaction transaction = new Transaction();
        transaction.setFromAccountId(requestDTO.getFromAccountId());
        transaction.setToAccountId(requestDTO.getToAccountId());
        transaction.setAmount(requestDTO.getAmount());

        Transaction savedTransaction = transactionService.createTransaction(transaction);
        return mapToResponseDTO(savedTransaction);
    }

    private TransactionResponseDTO mapToResponseDTO(Transaction transaction) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setId(transaction.getId());
        dto.setFromAccountId(transaction.getFromAccountId());
        dto.setToAccountId(transaction.getToAccountId());
        dto.setAmount(transaction.getAmount());
        return dto;
    }
}