package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.usermodel.User2;

public interface UserRepository extends JpaRepository<User2, Long> {

    Optional<User2> findByUsername(String username);
}