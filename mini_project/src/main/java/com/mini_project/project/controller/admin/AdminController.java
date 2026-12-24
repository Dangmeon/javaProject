package com.mini_project.project.controller.admin;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mini_project.project.dto.ProductDTO;
import com.mini_project.project.service.ProductService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

	private final ProductService productService;
	
//	private boolean isAdmin(HttpSession session) {
//
//	    String memId = (String) session.getAttribute("sid");
//
//	    return "admin".equals(memId);
//	}

	@GetMapping
	public String adminMain() {
		return "admin/adminMain";
	}

	@GetMapping("/product/list")
	public String productList(Model model) {

		List<ProductDTO> productList = productService.getAllProduct();

		model.addAttribute("productList", productList);

		return "admin/productList";
	}

	@GetMapping("/product/insertForm")
	public String insertForm() {
		
		return "admin/productInsertForm";
	}

	@PostMapping("/product/insert")
	public String insertProduct(ProductDTO dto) {

		productService.insertProduct(dto);

		return "redirect:/admin/product/list";
	}

	@ResponseBody
	@GetMapping("/product/prdNoCheck")
	public boolean prdNoCheck(@RequestParam String prdNo) {
	
		return productService.prdNoCheck(prdNo);
	}

	@GetMapping("/product/updateForm/{prdNo}")
	public String updateForm(@PathVariable String prdNo, Model model) {

		ProductDTO product = productService.getDetailProduct(prdNo);

		model.addAttribute("product", product);

		return "admin/productUpdateForm";
	}

	@PostMapping("/product/update")
	public String updateProduct(ProductDTO dto) {
		
		productService.updateProduct(dto);

		return "redirect:/admin/product/list";
	}

	@ResponseBody
	@DeleteMapping("/product/delete/{prdNo}")
	public boolean deleteProduct(@PathVariable String prdNo) {

		return productService.deleteProduct(prdNo);
	}

}
