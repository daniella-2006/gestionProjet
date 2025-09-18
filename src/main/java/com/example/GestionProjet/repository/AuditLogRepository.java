package com.example.GestionProjet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.GestionProjet.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog,Long> {

}
