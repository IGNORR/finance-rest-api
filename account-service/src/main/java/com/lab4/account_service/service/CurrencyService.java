package com.lab4.account_service.service;

import com.lab4.account_service.model.Currency;
import com.lab4.account_service.repository.CurrencyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CurrencyService {
    private final CurrencyRepository currencyRepository;

    public CurrencyService(CurrencyRepository currencyRepository) {
        this.currencyRepository = currencyRepository;
    }

    public Currency getCurrencyById(Long id) {
        return currencyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Валюту з ID " + id + " не знайдено"));
    }

    public Currency getByCode(String code) {
        return currencyRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Валюту " + code + " не знайдено"));
    }

    public List<Currency> getAll() {
        return currencyRepository.findAll();
    }

    public Currency create(Currency currency) {
        if (currencyRepository.existsByCode(currency.getCode())) {
            throw new IllegalArgumentException("Валюта з кодом " + currency.getCode() + " вже існує");
        }
        return currencyRepository.save(currency);
    }

    public Currency updateCurrency(Long id, Currency updatedData) {
        Currency existing = getCurrencyById(id);
        if (!existing.getCode().equals(updatedData.getCode()) && currencyRepository.existsByCode(updatedData.getCode())) {
            throw new IllegalArgumentException("Код валюти " + updatedData.getCode() + " вже використовується");
        }
        existing.setCode(updatedData.getCode());
        existing.setName(updatedData.getName());
        existing.setExchangeRate(updatedData.getExchangeRate());
        return currencyRepository.save(existing);
    }

    public void deleteCurrency(Long id) {
        if (!currencyRepository.existsById(id)) {
            throw new RuntimeException("Валюту з ID " + id + " не знайдено");
        }
        currencyRepository.deleteById(id);
    }
}