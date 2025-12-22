package com.example.nonConformity_system.domain.action;

import java.time.LocalDate;

import com.example.nonConformity_system.domain.enums.ActionStatus;
import com.example.nonConformity_system.domain.nonconformity.NonConformity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Action {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Enumerated(EnumType.ORDINAL)
	private ActionStatus status;
	private LocalDate completionDate;
	@ManyToOne
	private NonConformity nonConformity;
	

	public Action(){
		this.status = ActionStatus.PENDING;
	}
	
	public void complete() {
		if(this.status != ActionStatus.PENDING) {
			throw new IllegalStateException("Action already finished");
		}
		
		this.status = ActionStatus.COMPLETED;
		this.completionDate = LocalDate.now();
	}
	
	public void setNonConformity(NonConformity nonConformity) {
		this.nonConformity = nonConformity;
	}
	
	
}
