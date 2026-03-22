package com.finance.lab2.controller;

import com.finance.lab2.dto.TransactionRequestDTO;
import com.finance.lab2.dto.TransactionResponseDTO;
import com.finance.lab2.model.Transaction;
import com.finance.lab2.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // ОНОВЛЕНИЙ МЕТОД: Використовуємо Pageable. За замовчуванням видаємо 10 записів.
    @GetMapping
    public Page<TransactionResponseDTO> getAll(@PageableDefault(size = 10) Pageable pageable) {
        // Об'єкт Page має свій власний метод .map(), який зручно перетворює Entity в DTO
        return transactionService.getAllTransactions(pageable)
                .map(this::mapToResponseDTO);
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
        dto.setFromAccountId(transaction.getFromAccount().getId());
        dto.setToAccountId(transaction.getToAccount().getId());
        dto.setAmount(transaction.getAmount());
        dto.setTimestamp(transaction.getTimestamp());
        return dto;
    }
}