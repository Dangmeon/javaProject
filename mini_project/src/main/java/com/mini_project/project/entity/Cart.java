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
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cart {
	
	@Id
	private String cartNo;
	private String prdNo;
	private String memId;
	private int cartQty;

	public void addQty(int qty) {
	    this.cartQty += qty;
	}
}
