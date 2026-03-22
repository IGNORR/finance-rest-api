package com.finance.lab2.service;

import com.finance.lab2.model.Currency;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CurrencyService {
    private final List<Currency> currencies = new ArrayList<>();
    private Long nextId = 1L;

    public List<Currency> getAllCurrencies() { return currencies; }

    public Optional<Currency> getCurrencyById(Long id) {
        return currencies.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Currency createCurrency(Currency currency) {
        currency.setId(nextId++);
        currencies.add(currency);
        return currency;
    }
}