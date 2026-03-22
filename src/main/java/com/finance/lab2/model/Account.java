package com.finance.lab2.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_number", unique = true, nullable = false)
    private String accountNumber;

    private Double balance;

    // Багато рахунків належать одному користувачу
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Багато рахунків можуть використовувати одну валюту
    @ManyToOne
    @JoinColumn(name = "currency_id", nullable = false)
    private Currency currency;
}