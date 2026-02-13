package com.example.PremiereApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PremiereApplication.model.client;

public interface repositoryClientCom extends JpaRepository<client, Long> {
    
    client findByEmail(String email);
}