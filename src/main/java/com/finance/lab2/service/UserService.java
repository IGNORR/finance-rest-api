package com.finance.lab2.service;

import com.finance.lab2.model.User;
import com.finance.lab2.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Користувача з ID " + id + " не знайдено"));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // СТВОРЕННЯ: Перевіряємо, чи не зайнята пошта
    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Неможливо створити: Користувач з email " + user.getEmail() + " вже існує");
        }
        return userRepository.save(user);
    }

    // ДОДАНО: Оновлення (PUT)
    public User updateUser(Long id, User updatedData) {
        User existingUser = getUserById(id); // Використовуємо наш метод, він сам кине 404, якщо юзера немає

        // Перевіряємо, чи нова пошта не зайнята кимось іншим
        if (!existingUser.getEmail().equals(updatedData.getEmail()) && userRepository.existsByEmail(updatedData.getEmail())) {
            throw new RuntimeException("Неможливо оновити: Email " + updatedData.getEmail() + " вже зайнятий");
        }

        existingUser.setName(updatedData.getName());
        existingUser.setEmail(updatedData.getEmail());

        return userRepository.save(existingUser);
    }

    // ДОДАНО: Видалення (DELETE)
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Неможливо видалити: Користувача з ID " + id + " не знайдено");
        }
        userRepository.deleteById(id);
    }
}