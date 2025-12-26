package com.example.nonConformity_system.dto;

import java.time.LocalDate;
import java.util.List;

import com.example.nonConformity_system.domain.action.Action;
import com.example.nonConformity_system.domain.enums.CriticalLevel;
import com.example.nonConformity_system.domain.enums.NonConformityStatus;

public class CreateNonConformityRequest {

	private String title;
	private String description;
	private String urlEvidence;
	private boolean notifyClient;
	private boolean affectsSafety;
	private CriticalLevel criticalLevel;
	private boolean hasRelatedRegister;
	private Long impactSectorId; // vem como ID no request
	private LocalDate dispostisionDueDate;
	private NonConformityStatus status;
	private Long createdByUserId;
	private LocalDate createdAt;
	private List<Action> actions;

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}

	public String getUrlEvidence() {
		return urlEvidence;
	}

	public boolean isNotifyClient() {
		return notifyClient;
	}

	public boolean isAffectsSafety() {
		return affectsSafety;
	}

	public CriticalLevel getCriticalLevel() {
		return criticalLevel;
	}

	public boolean isHasRelatedRegister() {
		return hasRelatedRegister;
	}

	public Long getImpactSectorId() {
		return impactSectorId;
	}

	public LocalDate getDispostisionDueDate() {
		return dispostisionDueDate;
	}

	public NonConformityStatus getStatus() {
		return status;
	}

	public Long getCreatedByUserId() {
		return createdByUserId;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public List<Action> getActions() {
		return actions;
	}
}
