package com.naresh.security.controller;

import com.naresh.security.dto.LoginRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// One open endpoint plus one that just needs a logged-in user.
@RestController
public class SecurityController {

    // the bean from SecurityConfig, used here to verify the credentials
    private final AuthenticationManager authenticationManager;

    public SecurityController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @GetMapping("/api/public/hello")
    public Map<String, String> publicHello() {
        return Map.of("message", "public endpoint - no auth needed");
    }

    @GetMapping("/api/me")
    public Map<String, Object> me(Principal principal) {
        return Map.of(
                "username", principal.getName(),
                "authenticated", true
        );
    }

    // Form login for API clients: bad credentials throw AuthenticationException -> 401 (see AuthErrorHandler)
    @PostMapping("/api/auth/login")
    public Map<String, Object> login(@RequestBody LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));

        List<String> authorities = auth.getAuthorities().stream()
                .map(a -> a.getAuthority())
                .collect(Collectors.toList());

        return Map.of(
                "username", auth.getName(),
                "authorities", authorities
        );
    }
}
