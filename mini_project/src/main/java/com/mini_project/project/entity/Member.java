package com.mini_project.project.entity;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Member {
	
	@Id
	private String memId;
	
	private String memPwd;
	private String memName;
	private String memEmail;
	private String memHp;
	private String memZipcode;
	private String memAddress1;
	private String memAddress2;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate memJoinDate;
	
	@Column(name = "mem_role")
	private String memRole;
}
