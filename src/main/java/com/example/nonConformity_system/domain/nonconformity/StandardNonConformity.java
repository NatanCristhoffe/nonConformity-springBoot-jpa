package com.example.nonConformity_system.domain.nonconformity;

import jakarta.persistence.Entity;

@Entity
public class StandardNonConformity extends NonConformity {

    protected StandardNonConformity() {
        super();
    }

    public StandardNonConformity(String description) {
        super(description);
    }
}

