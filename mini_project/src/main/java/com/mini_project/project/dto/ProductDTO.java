package com.mini_project.project.dto;

import com.mini_project.project.entity.Product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
	
	private String prdNo;
	private String prdName;
	private int prdPrice;
	private int prdStock;
	private String prdDescript;
	private String prdImg;
	private String prdTopNote;
	private String prdMiddleNote;
	private String prdBaseNote;
	private String prdMood;
	

    public static ProductDTO fromEntity(Product product) {

        return ProductDTO.builder()
                .prdNo(product.getPrdNo())
                .prdName(product.getPrdName())
                .prdPrice(product.getPrdPrice())
                .prdStock(product.getPrdStock())
                .prdDescript(product.getPrdDescript())
                .prdImg(product.getPrdImg())
                .prdTopNote(product.getPrdTopNote())
                .prdMiddleNote(product.getPrdMiddleNote())
                .prdBaseNote(product.getPrdBaseNote())
                .prdMood(product.getPrdMood())
                .build();
    }
    
    public Product toEntity() {

        return Product.builder()
                .prdNo(prdNo)
                .prdName(prdName)
                .prdPrice(prdPrice)
                .prdStock(prdStock)
                .prdDescript(prdDescript)
                .prdImg(prdImg)
                .prdTopNote(prdTopNote)
                .prdMiddleNote(prdMiddleNote)
                .prdBaseNote(prdBaseNote)
                .prdMood(prdMood)
                .build();
    }
}
