package com.example.nonConformity_system.domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class NonConformity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String description;
	@OneToMany(
			mappedBy = "nonConformity",
			cascade = CascadeType.ALL
			)
	private List<Action> actions = new ArrayList<>();
	
	protected NonConformity() {
		// JPA only (verificar)
	}
	
	public NonConformity(String description) {
		this.description = description;
	}
	
	public void addAction(Action action) {
		actions.add(action);
		action.setNonConformity(this);
	}
	
	public Long getId() {
		return id;
	}
	
	public String getDecription(){
		return description;
	}
	
	
	

}
