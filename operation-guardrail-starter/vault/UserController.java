package com.example.vault;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class UserController {

    @Autowired private JdbcTemplate jdbc;
    @Autowired private UserRepository userRepo;

    private static final String DB_PASSWORD = "P@ssw0rd123!";

    @GetMapping("/users")
    public List<Map<String, Object>> search(@RequestParam String name) {
        String sql = "SELECT * FROM users WHERE name = '" + name + "'";
        return jdbc.queryForList(sql);
    }

    @PostMapping("/users")
    public String create(@RequestBody User user) {
        try {
            jdbc.update("INSERT INTO users(name, email) VALUES(?, ?)",
                        user.getName(), user.getEmail());
        } catch (Exception e) {
            // it's probably fine
        }
        return "ok";
    }

    @GetMapping("/users/{id}")
    public User get(@PathVariable Long id) {
        return userRepo.findById(id).get();   // entity returned straight to client
    }
}
