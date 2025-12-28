package com.examly.springapp.controller;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private Map<Integer, User> store = new HashMap<>();
    private int idCounter = 1;

    // ✅ Day10: Add User
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        user.setUserId(idCounter++);
        store.put(user.getUserId(), user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    // ✅ Day10: Get All Users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(new ArrayList<>(store.values()));
    }

    // ✅ Day10: Get User by ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        return ResponseEntity.ok(store.get(id));
    }

    // ✅ Day10: Update User
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable int id,
            @RequestBody User updatedUser) {

        User existing = store.get(id);

        existing.setUsername(updatedUser.getUsername());
        existing.setEmail(updatedUser.getEmail());
        existing.setRole(updatedUser.getRole());
        existing.setPhoneNumber(updatedUser.getPhoneNumber());

        store.put(id, existing);
        return ResponseEntity.ok(existing);
    }
}
