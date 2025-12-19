package com.example.nonConformity_system.domain.enums;

public enum ActionStatus {
	PENDING(1),
	COMPLETED(2),
	NOT_COMPLETED(3);
	
	private int code;
	
	private ActionStatus(int code){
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
