package com.spring_boot.projectEx.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.spring_boot.projectEx.dto.ProductDTO;

@Service
public interface IProductService {
	
	ArrayList<ProductDTO> listCtgProduct(String ctdId);
	
	ProductDTO detailViewProduct(String prdNo);

}
