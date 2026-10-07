package com.mini_project.project.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CartDTO {
	
	private String cartNo;
	private String prdNo;
	private int cartQty;

	private String prdName;
	private int prdPrice;
	private String prdImg;

}
