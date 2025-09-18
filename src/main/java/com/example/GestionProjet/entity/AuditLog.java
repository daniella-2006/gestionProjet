package com.example.GestionProjet.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String details;
    String entitytype;

    public AuditLog(String details, String entitytype) {
        this.details = details;
        this.entitytype = entitytype;
        
    }

}
