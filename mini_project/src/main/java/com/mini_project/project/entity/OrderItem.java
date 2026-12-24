package com.mini_project.project.entity;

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
public class OrderItem {
	
	@Id
	private String orderItemNo;
	private String orderNo;
	private String prdNo;
	private int orderQty;
	private int orderPrice;
}
