package com.example.GestionProjet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.GestionProjet.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
    
    public User findByUsername(String username);

}
