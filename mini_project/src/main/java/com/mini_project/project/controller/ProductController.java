package com.mini_project.project.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
		
		if(dto == null) {
		    return "redirect:/product/list";
		}
		
		model.addAttribute("dto", dto);
		
		return "product/productDetail";
	}
	
	@GetMapping("/mood")
	public String productMoodList(@RequestParam(required = false) String type, Model model) {
		
	    if(type == null || type.trim().isEmpty()) {
	        type = "REST";
	    }

	    model.addAttribute("prdList",productService.getProductByMood(type));
		
		model.addAttribute("selectedMood", type);
		
		return "product/moodList";
	}
	
	@GetMapping("/search")
	public String productSearch(@RequestParam String keyword, Model model) {
		
		if(keyword == null || keyword.trim().isEmpty()) {
		    return "redirect:/product/list";
		}
		
		List<ProductDTO> prdList = productService.searchProduct(keyword);
		
		model.addAttribute("prdList", prdList);
		model.addAttribute("keyword", keyword);
		
		return "product/productList";
	}

}
