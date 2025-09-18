package com.example.GestionProjet.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Attachment {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String filename;
    String contenttype;
 

    public Attachment(String filename, String contenttype) {
        this.filename = filename;
        this.contenttype = contenttype;
    }
    

}
