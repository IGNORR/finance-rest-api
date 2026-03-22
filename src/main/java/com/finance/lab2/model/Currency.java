package com.finance.lab2.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "currencies")
@Data // Генерує геттери, сеттери, toString, equals та hashCode
@NoArgsConstructor // Порожній конструктор для Hibernate
@AllArgsConstructor // Конструктор з усіма полями
public class Currency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code; // Наприклад: USD, UAH

    private String name; // Наприклад: Долар США, Гривня

    private Double exchangeRate; // Курс відносно базової валюти
}