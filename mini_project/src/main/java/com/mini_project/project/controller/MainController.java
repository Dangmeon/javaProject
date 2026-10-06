package com.mini_project.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mini_project.project.service.ProductService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MainController {
	
	private final ProductService productService;
	
	@GetMapping("/")
	public String main(Model model) {
		model.addAttribute("prdList", productService.getAllProduct());
		
		return "index";
	}
}
