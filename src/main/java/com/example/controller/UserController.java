package com.example.controller;

import com.example.entity.UserEntity;
import com.example.repository.UserRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// =======================================
// This class exposes REST APIs (endpoints)
// You will call these APIs using Postman
// Base URL for all APIs = /users
// =======================================
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepo userRepo;

    // Constructor Injection (Recommended)
    // Spring will automatically create UserRepo object & inject it here
    public UserController(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    // ============================================================
    // 1️⃣ CREATE User - POST METHOD
    // URL: http://localhost:8080/users
    // Body(JSON):
    // {
    //   "name": "Jaseem",
    //   "email": "jaseem@gmail.com"
    // }
    // ============================================================
    @PostMapping
    public UserEntity createUser(@RequestBody UserEntity user) {
        return userRepo.save(user); // inserts user into DB
    }

    // ============================================================
    // 2️⃣ GET all users - GET METHOD
    // URL: http://localhost:8080/users
    // ============================================================
    @GetMapping
    public List<UserEntity> getAllUsers() {
        return userRepo.findAll();  // SELECT * FROM users
    }

    // ============================================================
    // 3️⃣ GET user by ID - GET METHOD
    // URL: http://localhost:8080/users/1
    // ============================================================
    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Long id) {
        return userRepo.findById(id).orElse(null);
    }

    // ============================================================
    // 4️⃣ UPDATE user - PUT METHOD
    // URL: http://localhost:8080/users/1
    // Body(JSON):
    // {
    //   "name": "Updated Name",
    //   "email": "update@gmail.com"
    // }
    // ============================================================
    @PutMapping("/{id}")
    public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity updatedUser) {
        UserEntity existing = userRepo.findById(id).orElse(null);

        if(existing != null){
            existing.setName(updatedUser.getName());
            existing.setEmail(updatedUser.getEmail());
            return userRepo.save(existing);  // update DB
        }
        return null; // If no user found
    }

    // ============================================================
    // 5️⃣ DELETE user - DELETE METHOD
    // URL: http://localhost:8080/users/1
    // ============================================================
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepo.deleteById(id);     // DELETE FROM users WHERE id=?
        return "User deleted successfully!";
    }
}
