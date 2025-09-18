package com.example.GestionProjet.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String username;
    String password;
    String role;
    String status;
    String email;

    public User(String username, String password, String role, String status, String email) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.status = status;
        this.email = email;
    }

    public User() {
    }

}
