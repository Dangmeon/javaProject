package com.mini_project.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mini_project.project.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, String>{

	Optional<Cart> findByMemIdAndPrdNo(String memId, String prdNo);

	List<Cart> findByMemId(String memId);
	
	void deleteByMemId(String memId);
}
