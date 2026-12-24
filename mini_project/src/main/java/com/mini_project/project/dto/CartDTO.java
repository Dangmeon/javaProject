package com.mini_project.project.dto;

import com.mini_project.project.entity.Cart;
import com.mini_project.project.entity.Product;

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

	public static CartDTO fromEntity(Cart cart, Product product) {

	    return CartDTO.builder()
	            .cartNo(cart.getCartNo())
	            .prdNo(cart.getPrdNo())
	            .cartQty(cart.getCartQty())
	            .prdName(product.getPrdName())
	            .prdPrice(product.getPrdPrice())
	            .prdImg(product.getPrdImg())
	            .build();
	}
	
	public Cart toEntity(String memId) {

	    return Cart.builder()
	            .cartNo(cartNo)
	            .memId(memId)
	            .prdNo(prdNo)
	            .cartQty(cartQty)
	            .build();
	}
}
