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
public class Product {
	
	@Id
	private String prdNo;
	private String prdName;
	private int prdPrice;
	private int prdStock;
	private String prdDescript;
	private String prdImg;
	private String prdTopNote;
	private String prdMiddleNote;
	private String prdBaseNote;
	private String prdMood;

}
