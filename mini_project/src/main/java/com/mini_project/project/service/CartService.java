package com.mini_project.project.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mini_project.project.dto.CartDTO;
import com.mini_project.project.dto.MemberRequest;
import com.mini_project.project.entity.Cart;
import com.mini_project.project.entity.Member;
import com.mini_project.project.entity.Product;
import com.mini_project.project.repository.CartRepository;
import com.mini_project.project.repository.MemberRepository;
import com.mini_project.project.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {
	
	private final CartRepository cartRepository;
	private final ProductRepository productRepository;
	private final MemberRepository memberRepository;
	
	public boolean insertCart(String memId, String prdNo, int cartQty) {
		
		Cart cart = cartRepository.findByMemIdAndPrdNo(memId, prdNo).orElse(null);
		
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
		
		List<CartDTO> dto = new ArrayList<>();
		
		for(Cart cart : cartList) {
			
			Product product = productRepository.findById(cart.getPrdNo()).orElse(null);
			
			if(product == null) {
				continue;
			}
			
			CartDTO dtoList = CartDTO.builder()
					.cartNo(cart.getCartNo())
					.prdNo(cart.getPrdNo())
					.cartQty(cart.getCartQty())
					.prdName(product.getPrdName())
					.prdPrice(product.getPrdPrice())
					.prdImg(product.getPrdImg())
					.build();
			
			dto.add(dtoList);
		}
		
		return dto;
	}

	public boolean deleteCart(List<String> cartList) {
		
		for(String cartNo : cartList) {
			cartRepository.deleteById(cartNo);
		}
		return true;
	}

	public boolean updateCart(String cartNo, int cartQty) {
		
		Cart cart = cartRepository.findById(cartNo).orElse(null);
		
		if(cart == null) {
			return false;
		}
		
		cart.setCartQty(cartQty);
		cartRepository.save(cart);
		
		return true;
	}

	public MemberRequest getMemberInfo(String memId) {
		
		Member member = memberRepository.findById(memId).orElse(null);
		
		if(member == null) {
			return null;
		}
		
		String[] hp = member.getMemHp().split("-");
		
		return MemberRequest.builder()
				.memId(member.getMemId())
				.memName(member.getMemName())
				.memEmail(member.getMemEmail())
				.memAddress1(member.getMemAddress1())
				.memAddress2(member.getMemAddress2())
				.memZipcode(member.getMemZipcode())
				.hp1(hp[0])
				.hp2(hp[1])
				.hp3(hp[2])
				.build();
	}

	public List<CartDTO> getCartListByCartNo(List<String> cartNoList) {
		
		List<CartDTO> dtoList = new ArrayList<>();
		
		for(String cartNo : cartNoList) {
			Cart cart = cartRepository.findById(cartNo).orElse(null);
			
			if(cart == null) {
				continue;
			}
			
			Product product = productRepository.findById(cart.getPrdNo()).orElse(null);
			
			if(product == null) {
	            continue;
	        }
			
			CartDTO dto = CartDTO.builder()
					.cartNo(cart.getCartNo())
					.prdNo(cart.getPrdNo())
					.cartQty(cart.getCartQty())
					.prdName(product.getPrdName())
					.prdPrice(product.getPrdPrice())
					.prdImg(product.getPrdImg())
					.build();
			
			dtoList.add(dto);
		}
		
		return dtoList;
	}

}
