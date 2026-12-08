package com.naresh.security.dto;

/** Credentials posted to /api/auth/login. */
public record LoginRequest(String username, String password) {
}
