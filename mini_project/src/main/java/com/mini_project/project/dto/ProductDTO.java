package com.mini_project.project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
	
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
