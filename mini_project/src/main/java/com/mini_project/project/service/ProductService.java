package com.mini_project.project.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mini_project.project.dto.ProductDTO;
import com.mini_project.project.entity.Mood;
import com.mini_project.project.entity.Product;
import com.mini_project.project.repository.MoodRepository;
import com.mini_project.project.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	private final ProductRepository productRepository;
	private final MoodRepository moodRepository;
	
	public List<ProductDTO>  getAllProduct() {
		List<Product> productList = productRepository.findAll();
		List<ProductDTO> dtoList = new ArrayList<>();
		
		for(Product prd : productList) {
	        
			dtoList.add(ProductDTO.fromEntity(prd));
		}
		
		return dtoList;
	}
	
	public ProductDTO getDetailProduct(String prdNo) {
		Product product = productRepository.findById(prdNo).orElse(null);
		
		if(product == null) {
		    return null;
		}
		
		// Entity → DTO 변환
		return ProductDTO.fromEntity(product);
	}
	
	public String calculateMood(String topNote, String middleNote, String baseNote) {

	    int rest = 0;
	    int focus = 0;
	    int cozy = 0;
	    int refresh = 0;

	    String[] noteList = { topNote, middleNote, baseNote };

	    for(String note : noteList) {
	    	
	    	if(note == null || note.trim().isEmpty()) {
	            continue;
	        }
	    	
	        List<Mood> ruleList =
	                moodRepository.findByNoteName(note);

	        for(Mood rule : ruleList) {

	        	if("REST".equals(rule.getMoodType())) {
	                rest += rule.getScore();
	            }

	        	if("FOCUS".equals(rule.getMoodType())) {
	                focus += rule.getScore();
	            }

	        	if("COZY".equals(rule.getMoodType())) {
	                cozy += rule.getScore();
	            }

	        	if("REFRESH".equals(rule.getMoodType())) {
	                refresh += rule.getScore();
	            }
	        }
	    }

	    int max = Math.max(
	            Math.max(rest, focus),
	            Math.max(cozy, refresh)
	    );
	    
	    if(max == 0) {
	        return null;
	    }

	    if(max == rest) {
	        return "REST";
	    }

	    if(max == focus) {
	        return "FOCUS";
	    }

	    if(max == cozy) {
	        return "COZY";
	    }

	    return "REFRESH";
	}
	
	public List<ProductDTO> getProductByMood(String mood){
		
		List<Product> prdList = productRepository.findByPrdMood(mood);
		
		List<ProductDTO> dtoList = new ArrayList<>();
		
		for(Product prd : prdList) {
			dtoList.add(ProductDTO.fromEntity(prd));
		}
		
		return dtoList;
	}

	public void insertProduct(ProductDTO dto) {
		
		String mood = calculateMood(
				dto.getPrdTopNote(),
				dto.getPrdMiddleNote(),
				dto.getPrdBaseNote()
				);
		
		dto.setPrdMood(mood);
		
		Product product = dto.toEntity();
		
		productRepository.save(product);
		
	}

	public boolean prdNoCheck(String prdNo) {
	    return !productRepository.existsById(prdNo);
	}

	public void updateProduct(ProductDTO dto) {
		Product product = productRepository.findById(dto.getPrdNo()).orElse(null);
		
		if(product == null) {
	        return;
	    }

	    String mood = calculateMood(
	            dto.getPrdTopNote(),
	            dto.getPrdMiddleNote(),
	            dto.getPrdBaseNote()
	    );

	    product.setPrdName(dto.getPrdName());
	    product.setPrdPrice(dto.getPrdPrice());
	    product.setPrdStock(dto.getPrdStock());
	    product.setPrdImg(dto.getPrdImg());
	    product.setPrdTopNote(dto.getPrdTopNote());
	    product.setPrdMiddleNote(dto.getPrdMiddleNote());
	    product.setPrdBaseNote(dto.getPrdBaseNote());
	    product.setPrdDescript(dto.getPrdDescript());
	    product.setPrdMood(mood);

	    productRepository.save(product);
	}

	public boolean deleteProduct(String prdNo) { 
		
	    if(prdNo == null || !productRepository.existsById(prdNo)) {
	        return false;
	    }

	    productRepository.deleteById(prdNo);
		
		return true;
	}

	public List<ProductDTO> searchProduct(String keyword) {
		
		List<Product> prdList =
				productRepository.findByPrdNameContainingIgnoreCaseOrPrdTopNoteContainingIgnoreCaseOrPrdMiddleNoteContainingIgnoreCaseOrPrdBaseNoteContainingIgnoreCase(
						keyword,
						keyword,
						keyword,
						keyword
				);
		
		List<ProductDTO> dtoList = new ArrayList<>();
		
		for(Product prd : prdList) {
			
			dtoList.add(ProductDTO.fromEntity(prd));
		}
	
		return dtoList;
	}

}
