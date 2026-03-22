package com.finance.lab2.model; // перевір, щоб тут був твій правильний пакет

import jakarta.persistence.*; // Цей імпорт дуже важливий!
import lombok.Data;

@Entity // Каже Spring: "Створи для цього класу таблицю в базі даних"
@Table(name = "users") // Називаємо таблицю users
@Data
public class User {

    @Id // Вказує, що це головний ключ (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // База сама буде генерувати ID (1, 2, 3...)
    private Long id;

    private String name;

    private String email;

    // Якщо в тебе є інші поля з Лаби 2 - залишай їх!
}