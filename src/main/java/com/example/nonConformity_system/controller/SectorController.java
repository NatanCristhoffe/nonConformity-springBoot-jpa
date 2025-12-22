package com.example.nonConformity_system.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.nonConformity_system.domain.sector.Sector;
import com.example.nonConformity_system.service.SectorService;

@RestController
@RequestMapping("/sectors")
public class SectorController {
	
	private final SectorService service;
	public SectorController(SectorService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<Sector> create(@RequestBody Sector obj){
		obj = service.create(obj);
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(obj.getId())
				.toUri();
		return ResponseEntity.created(uri).body(obj);	}
	

}
