package com.example.nonConformity_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.nonConformity_system.domain.nonconformity.StandardNonConformity;

public interface NonConformityRepository
		extends JpaRepository<StandardNonConformity, Long> {
}
