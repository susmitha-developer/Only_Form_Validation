package com.example.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.jwtuti.JwtUtil;
import com.example.demo.usermodel.User2;

@RestController
@RequestMapping("/auth")
public class AuthController {

    

    @Autowired
    private JwtUtil jwtutil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody User2 user) {

        try {

            Authentication authentication =authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));

            UserDetails userDetails =(UserDetails) authentication.getPrincipal();

            String token =jwtutil.generateToken(userDetails);

            return ResponseEntity.ok(Map.of("token", token));

        } 
        catch (AuthenticationException e) {

            return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
        }
    }
}