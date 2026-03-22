package com.finance.lab2.controller;

import com.finance.lab2.dto.CurrencyRequestDTO;
import com.finance.lab2.dto.CurrencyResponseDTO;
import com.finance.lab2.model.Currency;
import com.finance.lab2.service.CurrencyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/currencies")
public class CurrencyController {
    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping
    public List<CurrencyResponseDTO> getAll() {
        return currencyService.getAllCurrencies().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurrencyResponseDTO> getById(@PathVariable Long id) {
        return currencyService.getCurrencyById(id).map(c -> ResponseEntity.ok(mapToDTO(c))).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CurrencyResponseDTO create(@Valid @RequestBody CurrencyRequestDTO dto) {
        Currency currency = new Currency();
        currency.setCode(dto.getCode());
        currency.setName(dto.getName());
        currency.setExchangeRate(dto.getExchangeRate());
        return mapToDTO(currencyService.createCurrency(currency));
    }

    private CurrencyResponseDTO mapToDTO(Currency currency) {
        CurrencyResponseDTO dto = new CurrencyResponseDTO();
        dto.setId(currency.getId());
        dto.setCode(currency.getCode());
        dto.setName(currency.getName());
        dto.setExchangeRate(currency.getExchangeRate());
        return dto;
    }
}