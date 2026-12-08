package com.naresh.security.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

// Bridges Spring Security to the user store; demo users sit in a map.
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final Map<String, UserDetails> users;

    public CustomUserDetailsService(PasswordEncoder encoder) {
        this.users = Map.of(
                "admin", new AppUser("admin", encoder.encode("admin123"), List.of("ADMIN", "USER"), true),
                "user", new AppUser("user", encoder.encode("user123"), List.of("USER"), true)
        );
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails user = users.get(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        return user;
    }
}