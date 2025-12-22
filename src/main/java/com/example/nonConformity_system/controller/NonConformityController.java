package com.example.nonConformity_system.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.nonConformity_system.domain.nonconformity.NonConformity;
import com.example.nonConformity_system.domain.nonconformity.StandardNonConformity;
import com.example.nonConformity_system.dto.CreateNonConformityRequest;
import com.example.nonConformity_system.dto.NonConformityResponse;
import com.example.nonConformity_system.service.NonConformityService;

@RestController
@RequestMapping("/nonconformities")
public class NonConformityController {
	private final NonConformityService service;
	public NonConformityController(NonConformityService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<NonConformityResponse> create(
			@RequestBody CreateNonConformityRequest request
			){
		NonConformityResponse response = service.create(request);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping
	public ResponseEntity<List<StandardNonConformity>> findAll(){
		List<StandardNonConformity> list = service.findAll();
		return ResponseEntity.ok().body(list);
	}

	@GetMapping("/{id}")
	public ResponseEntity<StandardNonConformity> findById(@PathVariable Long id){
		StandardNonConformity nc = service.findById(id);
		return ResponseEntity.ok().body(nc);
	}
	
}
