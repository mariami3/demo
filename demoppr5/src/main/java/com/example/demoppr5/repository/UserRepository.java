package com.example.demoppr5.repository;

import com.example.demoppr5.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
