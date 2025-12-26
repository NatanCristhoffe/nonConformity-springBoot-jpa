package com.example.nonConformity_system.domain.nonconformity;

import java.time.LocalDate;
import java.util.List;

import com.example.nonConformity_system.domain.action.Action;
import com.example.nonConformity_system.domain.enums.CriticalLevel;
import com.example.nonConformity_system.domain.enums.NonConformityStatus;
import com.example.nonConformity_system.domain.sector.Sector;

import jakarta.persistence.Entity;

@Entity
public class StandardNonConformity extends NonConformity {

    protected StandardNonConformity() {
    }

    public StandardNonConformity(
    		String title, String description,
    		String urlEvidence, boolean notifyClient,
    		boolean affectsSafety, CriticalLevel criticalLevel,
    		boolean hasRelatedRegister, Sector impactSectorId,
    		LocalDate dispostisionDueDate, NonConformityStatus status,
    		Long createdByUserId, LocalDate createdAt, List<Action>actions
    		) {
        super(title, description, urlEvidence, notifyClient,
        	affectsSafety, criticalLevel, hasRelatedRegister,
        	impactSectorId, dispostisionDueDate, status,
        	createdByUserId, createdAt, actions);
    }
}

