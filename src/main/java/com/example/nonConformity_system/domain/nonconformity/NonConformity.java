package com.example.nonConformity_system.domain.nonconformity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.nonConformity_system.domain.action.Action;
import com.example.nonConformity_system.domain.enums.CriticalLevel;
import com.example.nonConformity_system.domain.enums.NonConformityStatus;
import com.example.nonConformity_system.domain.sector.Sector;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public abstract class NonConformity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String description;
	private String urlEvidence;
	private boolean notifyClient;
	private boolean affectsSafety;
	private CriticalLevel criticalLevel;
	private boolean hasRelatedRegister;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name= "impact_sector_id", nullable = false)
	private Sector impactSector;
	private LocalDate dispostisionDueDate;
	private NonConformityStatus status;
	private Long createdByUserId;
	private LocalDate createdAt;
	
	@OneToMany(
			mappedBy = "nonConformity",
			cascade = CascadeType.ALL
			)
	private List<Action> actions = new ArrayList<>();
	
	protected NonConformity() {
		// JPA only (verificar)
	}
	
	public NonConformity(String description){
		this.description = description;
	}
	
	public NonConformity(
			String title, String description,
			String urlEvidence, boolean notifyClient,
			boolean affectsSafety, CriticalLevel criticalLevel,
			boolean hasRelatedRegister,
			Sector impactSectorId,
			LocalDate dispostisionDueDate,
			NonConformityStatus status, Long createdByUserId,
			LocalDate createdAt, List<Action> actions
		) {
		super();
		this.title = title;
		this.description = description;
		this.urlEvidence = urlEvidence;
		this.notifyClient = notifyClient;
		this.affectsSafety = affectsSafety;
		this.criticalLevel = criticalLevel;
		this.hasRelatedRegister = hasRelatedRegister;
		this.impactSector = impactSectorId;
		this.dispostisionDueDate = dispostisionDueDate;
		this.status = status;
		this.createdByUserId = createdByUserId;
		this.createdAt = createdAt;
		this.actions = actions;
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


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public String getUrlEvidence() {
		return urlEvidence;
	}


	public void setUrlEvidence(String urlEvidence) {
		this.urlEvidence = urlEvidence;
	}


	public boolean isNotifyClient() {
		return notifyClient;
	}


	public void setNotifyClient(boolean notifyClient) {
		this.notifyClient = notifyClient;
	}


	public boolean isAffectsSafety() {
		return affectsSafety;
	}


	public void setAffectsSafety(boolean affectsSafety) {
		this.affectsSafety = affectsSafety;
	}


	public CriticalLevel getCriticalLevel() {
		return criticalLevel;
	}


	public void setCriticalLevel(CriticalLevel criticalLevel) {
		this.criticalLevel = criticalLevel;
	}


	public boolean isHasRelatedRegister() {
		return hasRelatedRegister;
	}


	public void setHasRelatedRegister(boolean hasRelatedRegister) {
		this.hasRelatedRegister = hasRelatedRegister;
	}


	public Sector getImpactSector() {
		return impactSector;
	}


	public void setImpactSector(Sector impactSector) {
		this.impactSector = impactSector;
	}


	public LocalDate getDispostisionDueDate() {
		return dispostisionDueDate;
	}


	public void setDispostisionDueDate(LocalDate dispostisionDueDate) {
		this.dispostisionDueDate = dispostisionDueDate;
	}


	public NonConformityStatus getStatus() {
		return status;
	}


	public void setStatus(NonConformityStatus status) {
		this.status = status;
	}


	public Long getCreatedByUserId() {
		return createdByUserId;
	}


	public void setCreatedByUserId(Long createdByUserId) {
		this.createdByUserId = createdByUserId;
	}


	public LocalDate getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}


	public List<Action> getActions() {
		return actions;
	}


	public void setActions(List<Action> actions) {
		this.actions = actions;
	}


	public void setId(Long id) {
		this.id = id;
	}
	
	
	
	

}
