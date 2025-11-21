package com.example.demoppr5.service;

import com.example.demoppr5.model.User;
import com.example.demoppr5.repository.UserRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Асинхронное сохранение нового пользователя
    @Async
    public CompletableFuture<User> saveUserAsync(User user) {
        return CompletableFuture.completedFuture(userRepository.save(user));
    }

    // Синхронное сохранение (для PUT)
    public User saveUserSync(User user) {
        return userRepository.save(user);
    }

    // Удаление пользователя
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // Получение всех пользователей
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Получение пользователя по ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
}
