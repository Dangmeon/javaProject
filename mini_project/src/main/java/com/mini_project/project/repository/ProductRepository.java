package com.mini_project.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mini_project.project.entity.Product;

public interface ProductRepository extends JpaRepository<Product, String>{
	
	List<Product> findByPrdMood(String prdMood);

	List<Product> findByPrdNameContainingIgnoreCaseOrPrdTopNoteContainingIgnoreCaseOrPrdMiddleNoteContainingIgnoreCaseOrPrdBaseNoteContainingIgnoreCase(
			String prdNo, String prdTopNote, String prdMiddleNote, String prdBaseNote);
}
