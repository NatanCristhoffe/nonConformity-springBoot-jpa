package com.example.nonConformity_system.domain.enums;

public enum NonConformityStatus {
	CREATED(1),
	WAITING_ROOT_CAUSE(2),
	ROOT_CAUSE_DEFINED(3),
	WAITING_ACTIONS(4),
	ACTIONS_IN_PROGRESS(5),
	WAITING_EFFECTIVENESS_ANALYSIS(6),
	CLOSED(7);

	
	private int code;
	
	private NonConformityStatus(int code) {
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
