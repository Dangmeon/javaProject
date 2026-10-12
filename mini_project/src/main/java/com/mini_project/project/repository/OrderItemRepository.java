package com.mini_project.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mini_project.project.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, String>{

	void deleteByOrderNo(String orderNo);

	List<OrderItem> findByOrderNo(String orderNo);
}
