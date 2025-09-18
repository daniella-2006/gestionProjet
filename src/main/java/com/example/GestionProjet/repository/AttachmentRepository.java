package com.example.GestionProjet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.GestionProjet.entity.Attachment;

public interface AttachmentRepository extends JpaRepository<Attachment,Long> {

}
