# Spring Boot Security

Authentication and authorization the production way: **Spring Security filter chain, roles, method-level security, BCrypt password encoding**.

## Concepts covered

| Concept | Where |
|---------|-------|
| `SecurityFilterChain` + rule builder | `config/SecurityConfig.java` |
| Stateless API + CSRF disabled | `SecurityConfig` |
| BCrypt password encoder | `passwordEncoder()` bean |
| Custom `UserDetailsService` | `service/CustomUserDetailsService.java` |
| Custom `UserDetails` impl | `service/AppUser.java` |
| `@EnableMethodSecurity` + role rules | `SecurityConfig` |
| Path rules: `/api/public/**` open, `/api/admin/**` ADMIN | `SecurityConfig` |
| `@AuthenticationPrincipal` injection | `AdminController` |

## Demo users
| User | Password | Roles |
|------|----------|-------|
| admin | admin123 | ADMIN, USER |
| user | user123 | USER |

## Run
```bash
mvn spring-boot:run
```

## Rules enforced
```
GET /api/public/hello     -> 200 (everyone)
GET /api/me               -> 200 (any authenticated, basic auth)
GET /api/user-profile     -> 200 (any authenticated)
GET /api/admin/dashboard  -> 200 only with ROLE_ADMIN, else 403
anything else             -> 401 anonymously / 403 for normal user
```

## Try with curl
```bash
# no auth
curl localhost:8080/api/public/hello

# wrong credentials -> 401
curl -u admin:wrong localhost:8080/api/me

# user cannot reach admin -> 403
curl -u user:user123 localhost:8080/api/admin/dashboard

# admin can
curl -u admin:admin123 localhost:8080/api/admin/dashboard

# authenticated user profile
curl -u user:user123 localhost:8080/api/user-profile
```

## Key concepts
1. **Filter chain** filters every request before it reaches controllers.
2. **Authorization order matters** — specific rules first, `anyRequest` last.
3. Roles get a **ROLE_** prefix automatically (`hasRole("ADMIN")` → `ROLE_ADMIN`).
4. Passwords stored as **BCrypt** (salted, one-way) — never plain text.
5. `@PreAuthorize` puts rules close to the code — good for business-level control.
6. JWT/token auth (stateless, bearer) is the natural next step — covered in the projects/repo that follows this foundation.