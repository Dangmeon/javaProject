package com.mini_project.project.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mini_project.project.dto.CartDTO;
import com.mini_project.project.entity.Cart;
import com.mini_project.project.entity.Product;
import com.mini_project.project.repository.CartRepository;
import com.mini_project.project.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {
	
	private final CartRepository cartRepository;
	private final ProductRepository productRepository;
	
	public boolean insertCart(String memId, String prdNo, int cartQty) {
		
		Cart cart = cartRepository.findByMemIdAndPrdNo(memId, prdNo).orElse(null);
		
		if(cartQty <= 0) {
		    return false;
		}
		
		if(cart != null) {
			cart.addQty(cartQty);
			
			cartRepository.save(cart);
		}else {
			
			String cartNo = "C" + System.currentTimeMillis();
			
			Cart newCart = Cart.builder()
					.cartNo(cartNo)
			        .memId(memId)
			        .prdNo(prdNo)
			        .cartQty(cartQty)
			        .build();
			
			cartRepository.save(newCart);
		}
		
		return true;
	}
	
	public List<CartDTO> getCartList(String memId) {
		
		List<Cart> cartList = cartRepository.findByMemId(memId);
		
		List<CartDTO> dtoList = new ArrayList<>();
		
		for(Cart cart : cartList) {
			
			Product product = productRepository.findById(cart.getPrdNo()).orElse(null);
			
			if(product == null) {
				continue;
			}
			
			dtoList.add(CartDTO.fromEntity(cart, product));
			
		}
		
		return dtoList;
	}

	public boolean deleteCart(String memId, List<String> cartNoList) {
		
		for(String cartNo : cartNoList) {
			Cart cart = cartRepository.findById(cartNo).orElse(null);
			
			if(cart == null) {
				continue;
			}
			
			if(!memId.equals(cart.getMemId())) {
				return false;
			}
			
			cartRepository.deleteById(cartNo);
			
		}
		return true;
	}

	public boolean updateCart(String memId, String cartNo, int cartQty) {
		
		if(cartQty <= 0) {
	        return false;
	    }
		
		Cart cart = cartRepository.findById(cartNo).orElse(null);
		
		if(cart == null) {
			return false;
		}
		
		if(!memId.equals(cart.getMemId())) {
			return false;
		}
		
		cart.setCartQty(cartQty);
		cartRepository.save(cart);
		
		return true;
	}

	public List<CartDTO> getCartListByCartNo(String memId, List<String> cartNoList) {
		
		List<CartDTO> dtoList = new ArrayList<>();
		
		for(String cartNo : cartNoList) {
			Cart cart = cartRepository.findById(cartNo).orElse(null);
			
			if(cart == null) {
				continue;
			}
			
			if(!memId.equals(cart.getMemId())) {
			    continue;
			}
			
			Product product = productRepository.findById(cart.getPrdNo()).orElse(null);
			
			if(product == null) {
	            continue;
	        }
			
			dtoList.add(CartDTO.fromEntity(cart, product));
			
		}
		
		return dtoList;
	}

}
