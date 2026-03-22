package com.finance.lab2.controller;

import com.finance.lab2.dto.UserRequestDTO;
import com.finance.lab2.dto.UserResponseDTO;
import com.finance.lab2.model.User;
import com.finance.lab2.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDTO> getAll() {
        return userService.getAllUsers().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UserResponseDTO getById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return mapToResponseDTO(user);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO create(@Valid @RequestBody UserRequestDTO requestDTO) {
        User user = new User();
        user.setName(requestDTO.getName());
        user.setEmail(requestDTO.getEmail());

        User savedUser = userService.createUser(user);
        return mapToResponseDTO(savedUser);
    }

    // ДОДАНО: Оновлення (PUT)
    @PutMapping("/{id}")
    public UserResponseDTO update(@PathVariable Long id, @Valid @RequestBody UserRequestDTO requestDTO) {
        User userDetails = new User();
        userDetails.setName(requestDTO.getName());
        userDetails.setEmail(requestDTO.getEmail());

        User updatedUser = userService.updateUser(id, userDetails);
        return mapToResponseDTO(updatedUser);
    }

    // ДОДАНО: Видалення (DELETE)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    private UserResponseDTO mapToResponseDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }
}