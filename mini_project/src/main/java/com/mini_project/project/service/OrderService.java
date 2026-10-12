package com.mini_project.project.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mini_project.project.dto.OrdersDTO;
import com.mini_project.project.entity.Cart;
import com.mini_project.project.entity.OrderItem;
import com.mini_project.project.entity.Orders;
import com.mini_project.project.entity.Product;
import com.mini_project.project.repository.CartRepository;
import com.mini_project.project.repository.OrderItemRepository;
import com.mini_project.project.repository.OrdersRepository;
import com.mini_project.project.repository.ProductRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

	private final OrdersRepository ordersRepository;
	private final OrderItemRepository orderItemRepository;
	private final CartRepository cartRepository;
	private final ProductRepository productRepository;

	@Transactional
	public String insertOrder(OrdersDTO dto, List<String> cartNoList, String memId) {
		
		if(cartNoList == null || cartNoList.isEmpty()) {
            return null;
        }

		// 1. 주문번호 생성
		String orderNo = "O" + System.currentTimeMillis();

		// 2. 주문 정보 저장
		Orders orders = Orders.builder()
				.orderNo(orderNo)
				.orderDate(LocalDateTime.now())
				.memId(memId)
				.orderReceiver(dto.getOrderReceiver())
				.orderZipCode(dto.getOrderZipCode())
				.orderAddress1(dto.getOrderAddress1())
				.orderAddress2(dto.getOrderAddress2())
				.orderPh(dto.getOrderPh())
				.orderPay(dto.getOrderPay())
				.orderStatus("결제완료")
				.build();

		ordersRepository.save(orders);

		// 3. 주문상품 저장
		for (String cartNo : cartNoList) {
			
			Cart cart = cartRepository.findById(cartNo).orElse(null);

			if (cart == null) {
				continue;
			}
			
			if(!memId.equals(cart.getMemId())) {
                continue;
            }

			Product product = productRepository.findById(cart.getPrdNo()).orElse(null);

			if (product == null) {
				continue;
			}

			OrderItem item = OrderItem.builder()
					.orderItemNo("OI" + System.nanoTime())
					.orderNo(orderNo)
					.prdNo(product.getPrdNo())
					.orderQty(cart.getCartQty())
					.orderPrice(product.getPrdPrice())
					.build();

			orderItemRepository.save(item);

			// 4. 주문한 상품 장바구니에서 삭제
			cartRepository.deleteById(cartNo);
		}

		return orderNo;
	}

	public List<OrdersDTO> getAllOrders(String memId) {

		List<Orders> ordersList = ordersRepository.findByMemIdOrderByOrderDateDesc(memId);

		List<OrdersDTO> dtoList = new ArrayList<>();

		for (Orders order : ordersList) {

			 dtoList.add(OrdersDTO.fromEntity(order));
		}

		return dtoList;
	}

	public Orders getOrderDetail(String memId, String orderNo) {

	    Orders order = ordersRepository.findById(orderNo).orElse(null);

	    if(order == null) {
	        return null;
	    }

	    if(!memId.equals(order.getMemId())) {
	        return null;
	    }

	    return order;
	}

	public List<OrderItem> getOrderItemList(String orderNo) {

		return orderItemRepository.findByOrderNo(orderNo);
	}

	@Transactional
	public String insertDirectOrder(OrdersDTO dto, String directPrdNo, int directQty, String memId) {
		
		if(directQty <= 0) {
            return null;
        }
		
		Product product = productRepository.findById(directPrdNo).orElse(null);

		if (product == null) {
			return null;
		}
		
		// 1. 주문번호 생성
		String orderNo = "O" + System.currentTimeMillis();

		// 2. 주문 정보 저장
		Orders orders = Orders.builder().orderNo(orderNo)
				.orderDate(LocalDateTime.now()).memId(memId)
				.orderReceiver(dto.getOrderReceiver())
				.orderZipCode(dto.getOrderZipCode())
				.orderAddress1(dto.getOrderAddress1())
				.orderAddress2(dto.getOrderAddress2())
				.orderPh(dto.getOrderPh())
				.orderPay(dto.getOrderPay())
				.orderStatus("결제완료")
				.build();

		ordersRepository.save(orders);

		// 3. 주문상품 저장
		OrderItem item = OrderItem.builder()
				.orderItemNo("OI" + System.nanoTime())
				.orderNo(orderNo)
				.prdNo(product.getPrdNo())
				.orderQty(directQty)
				.orderPrice(product.getPrdPrice())
				.build();

		orderItemRepository.save(item);

		return orderNo;
	}

}