package com.mini_project.project.dto;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MemberRequest {
	
	private String memId;
	
	private String memPwd;
	private String memName;
	private String memEmail;
	private String hp1;
	private String hp2;
	private String hp3;
	private String memZipcode;
	private String memAddress1;
	private String memAddress2;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date memJoinDate;

}
