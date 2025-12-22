package com.example.nonConformity_system.domain.nonconformity;

import jakarta.persistence.Entity;

@Entity
public class ClientComplaintNonConformity extends NonConformity{
	private Long cjpOrCpf;
	private String clientName;
	private String clientPhone;
	
}
