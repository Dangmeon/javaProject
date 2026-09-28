package com.spring_boot.projectEx.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.spring_boot.projectEx.dto.ProductDTO;
import com.spring_boot.projectEx.service.ProductService;

@Controller
public class ProductController {
	@Autowired
	ProductService service;
	
	//카테고리병 상품 조회
	@GetMapping("/product/productListCtg/{ctgId}")
	public String productCtgList(@PathVariable String ctgId, Model model) {
		ArrayList<ProductDTO> prdList = service.listCtgProduct(ctgId);
		model.addAttribute("prdList",prdList);
		
		return "product/productCtgListView";
	}
	
	// 상품 상세 정보 조회
	@GetMapping("/product/detailViewProduct/{prdNo}")
	public String detailViewProduct(@PathVariable String prdNo, Model model) {
		ProductDTO dto = service.detailViewProduct(prdNo);
		model.addAttribute("prd", dto);
		
		return "product/productDetailView";
	}

}
