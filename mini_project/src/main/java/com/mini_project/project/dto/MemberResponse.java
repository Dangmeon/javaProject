package com.mini_project.project.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MemberResponse {
	
	private String memId;
	
	public MemberResponse(String memId) {
		this.memId = memId;
	}
}
