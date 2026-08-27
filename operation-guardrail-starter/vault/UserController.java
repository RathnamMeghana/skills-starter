package com.example.vault;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import org.springframework.beans.factory.annotation.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired private JdbcTemplate jdbc;
    @Autowired private UserRepository userRepo;

    @Value("${DB_PASSWORD}")
    private String dbPassword;

    // #3 fix: validate name param — must not be blank and max 255 chars
    @GetMapping("/users")
    public List<Map<String, Object>> search(
            @RequestParam @NotBlank @Size(max = 255) String name) {
        log.info("Searching users with name={}", name);
        String sql = "SELECT * FROM users WHERE name = ?";
        return jdbc.queryForList(sql, name);
    }

    // #5 fix: @Valid on request body to trigger bean validation constraints on User
    @PostMapping("/users")
    public ResponseEntity<String> create(@Valid @RequestBody User user) {
        try {
            jdbc.update("INSERT INTO users(name, email) VALUES(?, ?)",
                        user.getName(), user.getEmail());
        } catch (Exception e) {
            log.error("Failed to create user name={}, email={}: {}",
                      user.getName(), user.getEmail(), e.getMessage(), e);
            throw new RuntimeException("User creation failed", e);
        }
        return ResponseEntity.status(201).body("created");
    }

    // #6 fix: handle Optional properly instead of bare .get()
    // #7 fix: ownership check — user can only access their own record
    // #8 fix: return a DTO (Map) instead of the raw JPA entity
    @GetMapping("/users/{id}")
    public ResponseEntity<Map<String, Object>> get(@PathVariable Long id, Principal principal) {
        return userRepo.findById(id)
            .filter(user -> user.getName().equals(principal.getName()))
            .map(user -> {
                Map<String, Object> dto = Map.of(
                    "id", user.getId(),
                    "name", user.getName(),
                    "email", user.getEmail()
                );
                return ResponseEntity.ok(dto);
            })
            .orElseGet(() -> {
                log.warn("User not found or access denied for id={}", id);
                return ResponseEntity.status(404).build();
            });
    }
}
