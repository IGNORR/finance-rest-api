package com.lab4.transaction_service.controller;

import com.lab4.transaction_service.dto.TransactionRequestDTO;
import com.lab4.transaction_service.dto.TransactionResponseDTO;
import com.lab4.transaction_service.model.Transaction;
import com.lab4.transaction_service.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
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
    public Page<TransactionResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return transactionService.getAllTransactions(PageRequest.of(page, size))
                .map(this::mapToResponseDTO);
    }

    @GetMapping("/account/{accountId}")
    public List<TransactionResponseDTO> getByAccountId(@PathVariable Long accountId) {
        return transactionService.getByAccountId(accountId).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponseDTO create(@Valid @RequestBody TransactionRequestDTO requestDTO) {
        Transaction saved = transactionService.processTransfer(
                requestDTO.getFromAccountId(),
                requestDTO.getToAccountId(),
                requestDTO.getAmount()
        );
        return mapToResponseDTO(saved);
    }

    private TransactionResponseDTO mapToResponseDTO(Transaction transaction) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setId(transaction.getId());
        dto.setFromAccountId(transaction.getFromAccountId());
        dto.setToAccountId(transaction.getToAccountId());
        dto.setAmount(transaction.getAmount());
        dto.setReceivedAmount(transaction.getReceivedAmount());
        dto.setStatus(transaction.getStatus().name());
        dto.setTimestamp(transaction.getTimestamp());
        return dto;
    }
}