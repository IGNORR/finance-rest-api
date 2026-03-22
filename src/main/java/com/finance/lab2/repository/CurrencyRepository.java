package com.finance.lab2.repository;

import com.finance.lab2.model.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CurrencyRepository extends JpaRepository<Currency, Long> {
    // Тут можна буде потім додати пошук за кодом:
    // Optional<Currency> findByCode(String code);
    // Spring сам магічно напише SQL запит для пошуку за кодом!
    Optional<Currency> findByCode(String code);
    boolean existsByCode(String code);
}