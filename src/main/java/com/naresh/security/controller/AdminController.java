package com.naresh.security.controller;

import com.naresh.security.service.AppUser;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// Role-restricted endpoints; the URL rules live in SecurityConfig.
@RestController
@RequestMapping("/api")
public class AdminController {

    // ROLE_ADMIN only, per /api/admin/** in SecurityConfig
    @PreAuthorize("hasRole('ADMIN')")   // method security: checked after the URL rule passes
    @GetMapping("/admin/dashboard")
    public Map<String, Object> adminDashboard(Authentication auth) {
        return Map.of(
                "message", "Admin dashboard",
                "role", auth.getAuthorities(),
                "username", auth.getName()
        );
    }

    // Any logged-in user, injected as our own AppUser
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/user-profile")
    public Map<String, Object> profile(@AuthenticationPrincipal AppUser user) {
        return Map.of(
                "username", user.getUsername(),
                "roles", user.getRoles()
        );
    }
}