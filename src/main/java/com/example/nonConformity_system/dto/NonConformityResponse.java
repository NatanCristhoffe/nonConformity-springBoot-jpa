package com.example.nonConformity_system.dto;

public class NonConformityResponse {
	private Long id;
	private String description;
	
	public NonConformityResponse(Long id, String description) {
		this.id = id;
		this.description = description;
	}
	
	public Long getId(){
		return id;
	}
	
	public String getDescription() {
		return description;
	}
}
