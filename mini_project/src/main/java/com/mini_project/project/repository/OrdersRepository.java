package com.mini_project.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mini_project.project.entity.Orders;

public interface OrdersRepository extends JpaRepository<Orders, String>{
	
	List<Orders> findByMemIdOrderByOrderDateDesc(String memId);
	
	// OrdersRepository
	List<Orders> findByMemId(String memId);

}
