package com.example.nonConformity_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.nonConformity_system.domain.NonConformity;

public interface NonConformityRepository
		extends JpaRepository<NonConformity, Long> {
}
