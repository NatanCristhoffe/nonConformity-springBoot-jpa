package com.example.nonConformity_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.nonConformity_system.domain.sector.Sector;

public interface SectorRepository extends JpaRepository<Sector, Long>{

}
