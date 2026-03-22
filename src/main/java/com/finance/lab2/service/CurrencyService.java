package com.finance.lab2.service;

import com.finance.lab2.model.Currency;
import com.finance.lab2.repository.CurrencyRepository;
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

    public List<Currency> getAll() {
        return currencyRepository.findAll();
    }

    // СТВОРЕННЯ: з перевіркою на унікальність коду
    public Currency create(Currency currency) {
        if (currencyRepository.existsByCode(currency.getCode())) {
            throw new RuntimeException("Валюта з кодом " + currency.getCode() + " вже існує");
        }
        return currencyRepository.save(currency);
    }

    // ОНОВЛЕННЯ (PUT)
    public Currency updateCurrency(Long id, Currency updatedData) {
        Currency existing = getCurrencyById(id);

        // Якщо код змінюється, перевіряємо чи новий код не зайнятий
        if (!existing.getCode().equals(updatedData.getCode()) && currencyRepository.existsByCode(updatedData.getCode())) {
            throw new RuntimeException("Код валюти " + updatedData.getCode() + " вже використовується");
        }

        existing.setCode(updatedData.getCode());
        existing.setName(updatedData.getName());
        existing.setExchangeRate(updatedData.getExchangeRate());

        return currencyRepository.save(existing);
    }

    // ВИДАЛЕННЯ (DELETE)
    public void deleteCurrency(Long id) {
        if (!currencyRepository.existsById(id)) {
            throw new RuntimeException("Неможливо видалити: Валюту з ID " + id + " не знайдено");
        }
        currencyRepository.deleteById(id);
    }
}