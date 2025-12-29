package com.payout.user_service.controller;

import com.payout.user_service.entity.User;
import com.payout.user_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;  // Add this import

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/all")  // This will be: /api/users/all
    public ResponseEntity<List<User>> getAllUsers() {  // Change return type to List<User>
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);  // No casting needed
    }

    // You might also want a simple GET /api/users endpoint
    @GetMapping
    public ResponseEntity<List<User>> getAllUsersSimple() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
}