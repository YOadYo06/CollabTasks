package com.example.collabtasks.collabtasks.repository;

import com.example.collabtasks.collabtasks.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

}
