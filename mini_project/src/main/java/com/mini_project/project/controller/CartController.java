package com.mini_project.project.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mini_project.project.dto.CartDTO;
import com.mini_project.project.dto.MemberRequest;
import com.mini_project.project.service.CartService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/product")
@RequiredArgsConstructor
public class CartController {
	
	private final CartService cartService;
	
	@ResponseBody
	@PostMapping("/cart")
	public boolean insertCart(String prdNo, int cartQty, HttpSession session) {
		
		String memId = (String) session.getAttribute("sid");
		
	    if(memId == null) {
	        return false;
	    }
		
		return cartService.insertCart(memId, prdNo, cartQty);
	}
	
	@GetMapping("/cart/list")
	public String getCartList(Model model, HttpSession session){
		
		String memId = (String) session.getAttribute("sid");
		
	    if(memId == null){
	        return "redirect:/member/loginForm";
	    }
		
		List<CartDTO> cartList = cartService.getCartList(memId);
		
		model.addAttribute("cartList", cartList);
		
		return "cart/cartList";
	}
	
	@ResponseBody
	@DeleteMapping("/cart/delete")
	public boolean cartDelete(@RequestParam("cartNo") List<String> cartList) {
		return cartService.deleteCart(cartList);
	}
	
	@ResponseBody
	@PostMapping("/cart/update")
	public boolean cartUpdate(String cartNo, int cartQty) {
		return cartService.updateCart(cartNo, cartQty);
	}
	

}
