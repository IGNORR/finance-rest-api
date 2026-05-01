package com.lab4.account_service.controller;

import com.lab4.account_service.dto.LimitRequestDTO;
import com.lab4.account_service.dto.LimitResponseDTO;
import com.lab4.account_service.model.Limit;
import com.lab4.account_service.service.LimitService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/limits")
public class LimitController {

    private final LimitService limitService;

    public LimitController(LimitService limitService) {
        this.limitService = limitService;
    }

    @GetMapping
    public List<LimitResponseDTO> getAll() {
        return limitService.getAllLimits().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public LimitResponseDTO getById(@PathVariable Long id) {
        return mapToResponseDTO(limitService.getById(id));
    }

    @GetMapping("/account/{accountId}")
    public LimitResponseDTO getActiveByAccountId(@PathVariable Long accountId) {
        return limitService.findByAccountIdAndActiveTrue(accountId)
                .map(this::mapToResponseDTO)
                .orElse(null);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LimitResponseDTO create(@Valid @RequestBody LimitRequestDTO requestDTO) {
        Limit saved = limitService.createLimit(
                requestDTO.getAccountId(),
                requestDTO.getDailyLimitAmount(),
                requestDTO.isActive()
        );
        return mapToResponseDTO(saved);
    }

    @PutMapping("/{id}")
    public LimitResponseDTO update(@PathVariable Long id, @Valid @RequestBody LimitRequestDTO requestDTO) {
        Limit updated = limitService.updateLimit(id, requestDTO.getDailyLimitAmount(), requestDTO.isActive());
        return mapToResponseDTO(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        limitService.deleteLimit(id);
    }

    private LimitResponseDTO mapToResponseDTO(Limit limit) {
        LimitResponseDTO dto = new LimitResponseDTO();
        dto.setId(limit.getId());
        if (limit.getAccount() != null) dto.setAccountId(limit.getAccount().getId());
        dto.setDailyLimitAmount(limit.getDailyLimitAmount());
        dto.setActive(limit.isActive());
        return dto;
    }
}