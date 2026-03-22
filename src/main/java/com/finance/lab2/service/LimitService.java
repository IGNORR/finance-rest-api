package com.finance.lab2.service;

import com.finance.lab2.model.Limit;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LimitService {
    private final List<Limit> limits = new ArrayList<>();
    private Long nextId = 1L;

    public List<Limit> getAllLimits() { return limits; }

    public Optional<Limit> getLimitById(Long id) {
        return limits.stream().filter(l -> l.getId().equals(id)).findFirst();
    }

    public Limit createLimit(Limit limit) {
        limit.setId(nextId++);
        limit.setActive(true); // За замовчуванням ліміт активний
        limits.add(limit);
        return limit;
    }
}