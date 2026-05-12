package com.example.demo.securittyyy;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.demo.config.CustomeUsrDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfigure {

    @Autowired
    private CustomeUsrDetailsService customeUsrDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth.requestMatchers(
                        HttpMethod.POST,
                        "/first/create",
                        "/auth/login"
                ).permitAll()

                .requestMatchers("/home")
                .permitAll()

                .requestMatchers("/first/sec/**")
                .authenticated()

                .anyRequest()
                .permitAll()
            )

            .formLogin(form -> form.disable())

            .logout(logout -> logout
                .logoutSuccessUrl("/home")
                .permitAll()
            )

            .csrf(csrf -> csrf.disable());

        return http.build();
    }



    @Bean
    public UserDetailsService userDetailsService() {
        return customeUsrDetailsService;
    }


    

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(DaoAuthenticationProvider provider) {

        return new ProviderManager(List.of(provider));
    }
}