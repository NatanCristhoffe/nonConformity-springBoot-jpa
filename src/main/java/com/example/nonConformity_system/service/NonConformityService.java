package com.example.nonConformity_system.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.nonConformity_system.domain.NonConformity;
import com.example.nonConformity_system.dto.CreateNonConformityRequest;
import com.example.nonConformity_system.dto.NonConformityResponse;
import com.example.nonConformity_system.repository.NonConformityRepository;

@Service
public class NonConformityService {
	private final NonConformityRepository repository;
	
    public NonConformityService(NonConformityRepository repository) {
        this.repository = repository;
    }
    
    public NonConformityResponse create(
    		CreateNonConformityRequest request
    	) {
    	NonConformity nc = new NonConformity(request.getDescription());
    	repository.save(nc);
    	return new NonConformityResponse(nc.getId(), nc.getDecription());
    }
    
    public List<NonConformity> findAll(){
    	return repository.findAll();
    }
}
