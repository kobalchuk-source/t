package org.example.tpotest;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserRestController {

    private final UserService service;

    public UserRestController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return service.findById(id).orElseThrow();
    }

    @GetMapping("/username/{username}")
    public User getByUsername(@PathVariable String username) {
        return service.findByUsername(username).orElseThrow();
    }

    @PostMapping
    public User addUser(@Valid @RequestBody User user) {
        return service.save(user);
    }
}