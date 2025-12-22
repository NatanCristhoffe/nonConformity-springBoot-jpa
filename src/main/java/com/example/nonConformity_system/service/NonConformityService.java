package com.example.nonConformity_system.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.nonConformity_system.domain.nonconformity.StandardNonConformity;
import com.example.nonConformity_system.dto.CreateNonConformityRequest;
import com.example.nonConformity_system.dto.NonConformityResponse;
import com.example.nonConformity_system.repository.NonConformityRepository;
import com.example.nonConformity_system.service.exceptions.ResourceNotFoundException;

@Service
public class NonConformityService {
	@Autowired
	private NonConformityRepository repository;
    
    public StandardNonConformity findById(Long id) {
    	Optional<StandardNonConformity> nc = repository.findById(id);
    	return nc.orElseThrow(() -> new ResourceNotFoundException(id));
    }
    
    public NonConformityResponse create(
    		CreateNonConformityRequest request
    	) {
    	StandardNonConformity nc = new StandardNonConformity(request.getDescription());
    	repository.save(nc);
    	return new NonConformityResponse(nc.getId(), nc.getDecription());
    }
    
    public List<StandardNonConformity> findAll(){
    	return repository.findAll();
    }
    
    

}
