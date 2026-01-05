package com.example.entity;

import jakarta.persistence.*;

// ===============================
// This class represents a table in DB
// Table Name: users
// ===============================
@Entity                     // Tells JPA this is an entity/table
@Table(name = "users")      // DB table name (optional but clearer)
public class UserEntity {

    @Id                                         // Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Auto increment (1,2,3...)
    private Long id;

    @Column(nullable = false)   // Cannot be null
    private String name;

    @Column(unique = true)      // Email must be unique
    private String email;

    // ===============================
    // Default constructor (required)
    // ===============================
    public UserEntity() {}

    // ===============================
    // Optional constructor for use in future
    // ===============================
    public UserEntity(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // ===============================
    // Getters & Setters
    // ===============================
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
