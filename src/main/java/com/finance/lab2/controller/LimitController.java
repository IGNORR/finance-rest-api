package com.finance.lab2.controller;

import com.finance.lab2.dto.LimitRequestDTO;
import com.finance.lab2.dto.LimitResponseDTO;
import com.finance.lab2.model.Limit;
import com.finance.lab2.service.LimitService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
        return limitService.getAllLimits().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LimitResponseDTO> getById(@PathVariable Long id) {
        return limitService.getLimitById(id).map(l -> ResponseEntity.ok(mapToDTO(l))).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LimitResponseDTO create(@Valid @RequestBody LimitRequestDTO dto) {
        Limit limit = new Limit();
        limit.setAccountId(dto.getAccountId());
        limit.setDailyLimitAmount(dto.getDailyLimitAmount());
        return mapToDTO(limitService.createLimit(limit));
    }

    private LimitResponseDTO mapToDTO(Limit limit) {
        LimitResponseDTO dto = new LimitResponseDTO();
        dto.setId(limit.getId());
        dto.setAccountId(limit.getAccountId());
        dto.setDailyLimitAmount(limit.getDailyLimitAmount());
        dto.setActive(limit.isActive());
        return dto;
    }
}