package com.mini_project.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mini_project.project.dto.ProductDTO;
import com.mini_project.project.service.ProductService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {
	
	private final ProductService productService;

	
	@GetMapping("/list")
	public String productList(Model model) {
		
		model.addAttribute("prdList", productService.getAllProduct());
		
		return "product/productList";
	}
	
	@GetMapping("/detail/{prdNo}")
	public String productDetail(@PathVariable String prdNo, Model model) {
		
		ProductDTO dto = productService.getDetailProduct(prdNo);
		
		model.addAttribute("dto", dto);
		
		return "product/productDetail";
	}
}
