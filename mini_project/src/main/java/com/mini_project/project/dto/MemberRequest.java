package com.mini_project.project.dto;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.mini_project.project.entity.Member;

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
	
	public static MemberRequest fromEntity(Member member) {

	    String[] hp = {"", "", ""};

	    if(member.getMemHp() != null) {
	        String[] splitHp = member.getMemHp().split("-");

	        if(splitHp.length == 3) {
	            hp = splitHp;
	        }
	    }

	    return MemberRequest.builder()
	            .memId(member.getMemId())
	            .memEmail(member.getMemEmail())
	            .memAddress1(member.getMemAddress1())
	            .memAddress2(member.getMemAddress2())
	            .memZipcode(member.getMemZipcode())
	            .hp1(hp[0])
	            .hp2(hp[1])
	            .hp3(hp[2])
	            .build();
	}
}
