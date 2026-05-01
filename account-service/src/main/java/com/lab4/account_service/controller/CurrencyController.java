package com.lab4.account_service.controller;

import com.lab4.account_service.dto.CurrencyRequestDTO;
import com.lab4.account_service.dto.CurrencyResponseDTO;
import com.lab4.account_service.model.Currency;
import com.lab4.account_service.service.CurrencyService;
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
        return mapToResponseDTO(currencyService.getCurrencyById(id));
    }

    @GetMapping("/code/{code}")
    public CurrencyResponseDTO getByCode(@PathVariable String code) {
        return mapToResponseDTO(currencyService.getByCode(code));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CurrencyResponseDTO create(@Valid @RequestBody CurrencyRequestDTO requestDTO) {
        Currency currency = new Currency();
        currency.setCode(requestDTO.getCode().toUpperCase());
        currency.setName(requestDTO.getName());
        currency.setExchangeRate(requestDTO.getExchangeRate());
        return mapToResponseDTO(currencyService.create(currency));
    }

    @PutMapping("/{id}")
    public CurrencyResponseDTO update(@PathVariable Long id, @Valid @RequestBody CurrencyRequestDTO requestDTO) {
        Currency currency = new Currency();
        currency.setCode(requestDTO.getCode().toUpperCase());
        currency.setName(requestDTO.getName());
        currency.setExchangeRate(requestDTO.getExchangeRate());
        return mapToResponseDTO(currencyService.updateCurrency(id, currency));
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