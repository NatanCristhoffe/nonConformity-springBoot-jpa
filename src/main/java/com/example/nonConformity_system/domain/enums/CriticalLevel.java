package com.example.nonConformity_system.domain.enums;

public enum CriticalLevel {
	lOW(1),
	MEDIUM(2),
	HIGH(3);
	
	private int code;
	
	private CriticalLevel(int code) {
		this.code = code;
	}
	
	public int getCode() {
		return code;
	}
	
	public static ActionStatus valueOf(int code) {
		for(ActionStatus action : ActionStatus.values()) {
			if(action.getCode() == code) {
				return action;
			}
		}	
		throw new IllegalArgumentException("Invalid OrderStatusCode");
	}
}
