package com.example.nonConformity_system.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.nonConformity_system.domain.sector.Sector;
import com.example.nonConformity_system.repository.SectorRepository;
import com.example.nonConformity_system.service.exceptions.ResourceNotFoundException;

@Service
public class SectorService {
	@Autowired
	private SectorRepository repository;
	
	public Sector findById(Long id){
		Optional<Sector> sc = repository.findById(id);
		return sc.orElseThrow(() -> new ResourceNotFoundException(id));
	}
	
	public Sector create(Sector obj) {
		return repository.save(obj);
	}
	
	public Sector update(Sector obj) {
		Sector sc = repository.findById(obj.getId()).orElseThrow(() -> new ResourceNotFoundException(obj.getId()));
		sc.setName(obj.getName());
		return repository.save(sc);
	}
	

}
