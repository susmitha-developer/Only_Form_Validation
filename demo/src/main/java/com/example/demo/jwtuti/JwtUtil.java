package com.example.demo.jwtuti;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component  //bean
public class JwtUtil {
        

    private static final String SEC_STRING ="yH3kL9aQxP2mV8nT7sW4cF6dJ1uR5bX9eK0pL2qZ7tY=";
    

    private final SecretKey SECU_SECRET_KEY =Keys.hmacShaKeyFor(SEC_STRING.getBytes());

    public String generateToken(UserDetails userDetails) {

        return Jwts.builder()
              
        
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(SECU_SECRET_KEY, SignatureAlgorithm.HS256)
                .compact();
    }
}