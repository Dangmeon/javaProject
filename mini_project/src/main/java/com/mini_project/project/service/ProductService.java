package com.mini_project.project.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mini_project.project.dto.ProductDTO;
import com.mini_project.project.entity.Product;
import com.mini_project.project.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	private final ProductRepository productRepository;
	
	public List<Product>  getAllProduct() {
		return productRepository.findAll();
	}
	
	public ProductDTO getDetailProduct(String prdNo) {
		Product product = productRepository.findById(prdNo).orElse(null);
		
		if(product == null) {
		    return null;
		}
		
		// Entity → DTO 변환
		ProductDTO dto = ProductDTO.builder()
				.prdNo(product.getPrdNo())
				.prdName(product.getPrdName())
				.prdPrice(product.getPrdPrice())
				.prdStock(product.getPrdStock())
				.prdDescript(product.getPrdDescript())
				.prdMood(product.getPrdMood())
				.prdTopNote(product.getPrdTopNote())
				.prdMiddleNote(product.getPrdMiddleNote())
				.prdBaseNote(product.getPrdBaseNote())
				.prdImg(product.getPrdImg())
				.build();
		
		return dto;
	}
	
	public List<Product> getProductByMood(String mood){
		return productRepository.findByPrdMood(mood);
	}

}
