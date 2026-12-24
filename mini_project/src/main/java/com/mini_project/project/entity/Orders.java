package com.mini_project.project.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Orders {

	@Id
	private String orderNo;
	private LocalDateTime orderDate;
	private String memId;
	private String orderReceiver;
	private String orderZipCode;
	private String orderAddress1;
	private String orderAddress2;
	private String orderPh;
	private String orderPay;
	private String orderStatus;
	
}