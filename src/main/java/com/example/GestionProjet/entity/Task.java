package com.example.GestionProjet.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String description;
    String status;
    int progresspercent;
    String title;

    public Task(String description, String status, int progresspercent, String title) {
        this.description = description;
        this.status = status;
        this.progresspercent = progresspercent;
        this.title = title;
    }

}
