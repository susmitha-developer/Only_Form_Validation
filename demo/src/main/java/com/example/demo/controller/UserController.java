package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.repository.UserRepository;
import com.example.demo.usermodel.User2;

@RestController
@RequestMapping("/first")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ================= CREATE =================

    @PostMapping("/create")
    public User2 createUser(
            @RequestBody User2 user2) {

        String encodedPassword =
                passwordEncoder.encode(
                        user2.getPassword()
                );

        user2.setPassword(encodedPassword);

        return userRepository.save(user2);
    }

    // ================= READ ALL =================

    @GetMapping("/sec")
    public List<User2> getAllUsers() {

        return userRepository.findAll();
    }

    // ================= READ BY ID =================

    @GetMapping("/sec/{id}")
    public User2 getUserById(
            @PathVariable Long id) {

        return userRepository.findById(id).orElse(null);
    }

    // ================= UPDATE =================

    @PutMapping("/update/{id}")
    public User2 updateUser(
            @PathVariable Long id,
            @RequestBody User2 user2) {

        User2 existingUser =
                userRepository.findById(id)
                .orElse(null);

        if (existingUser != null) {

            existingUser.setUsername(
                    user2.getUsername()
            );

            String encodedPassword =
                    passwordEncoder.encode(
                            user2.getPassword()
                    );

            existingUser.setPassword(
                    encodedPassword
            );

            return userRepository.save(
                    existingUser
            );
        }

        return null;
    }

    // ================= DELETE =================

    @DeleteMapping("/th/{id}")
    public String deleteUser(
            @PathVariable Long id) {

        userRepository.deleteById(id);

        return "User deleted successfully";
    }
}
