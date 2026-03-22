package com.finance.lab2.controller;

import com.finance.lab2.dto.CurrencyRequestDTO;
import com.finance.lab2.dto.CurrencyResponseDTO;
import com.finance.lab2.model.Currency;
import com.finance.lab2.service.CurrencyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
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
        return currencyService.getAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public CurrencyResponseDTO getById(@PathVariable Long id) {
        Currency currency = currencyService.getCurrencyById(id);
        return mapToResponseDTO(currency);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CurrencyResponseDTO create(@Valid @RequestBody CurrencyRequestDTO requestDTO) {
        Currency currency = new Currency();
        currency.setCode(requestDTO.getCode().toUpperCase());
        currency.setName(requestDTO.getName());
        currency.setExchangeRate(requestDTO.getExchangeRate());

        Currency saved = currencyService.create(currency);
        return mapToResponseDTO(saved);
    }

    @PutMapping("/{id}")
    public CurrencyResponseDTO update(@PathVariable Long id, @Valid @RequestBody CurrencyRequestDTO requestDTO) {
        Currency details = new Currency();
        details.setCode(requestDTO.getCode().toUpperCase());
        details.setName(requestDTO.getName());
        details.setExchangeRate(requestDTO.getExchangeRate());

        Currency updated = currencyService.updateCurrency(id, details);
        return mapToResponseDTO(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        currencyService.deleteCurrency(id);
    }

    private CurrencyResponseDTO mapToResponseDTO(Currency currency) {
        CurrencyResponseDTO dto = new CurrencyResponseDTO();
        dto.setId(currency.getId());
        dto.setCode(currency.getCode());
        dto.setName(currency.getName());
        dto.setExchangeRate(currency.getExchangeRate());
        return dto;
    }
}