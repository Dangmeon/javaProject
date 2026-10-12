package com.mini_project.project.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mini_project.project.dto.CartDTO;
import com.mini_project.project.dto.MemberRequest;
import com.mini_project.project.dto.OrdersDTO;
import com.mini_project.project.dto.ProductDTO;
import com.mini_project.project.entity.OrderItem;
import com.mini_project.project.entity.Orders;
import com.mini_project.project.service.CartService;
import com.mini_project.project.service.MemberService;
import com.mini_project.project.service.OrderService;
import com.mini_project.project.service.ProductService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final CartService cartService;
    private final OrderService orderService;
    private final ProductService productService;
    private final MemberService memberService;

    @PostMapping("/orderForm")
    public String orderForm(
            @RequestParam("cartNo") List<String> cartNoList,
            Authentication authentication,
            Model model) {

    	String memId = authentication.getName();

        MemberRequest member = memberService.getMemberInfo(memId);

        List<CartDTO> orderList = cartService.getCartListByCartNo(memId, cartNoList);

        model.addAttribute("member", member);
        model.addAttribute("orderList", orderList);

        return "order/orderForm";
    }
    
    @PostMapping("/orderComplete")
    public String orderComplete(OrdersDTO ordersDTO, Authentication authentication, Model model, 
    							@RequestParam(value = "cartNo", required=false) List<String> cartNoList,
    							@RequestParam(value = "directPrdNo", required=false) String directPrdNo,
    							@RequestParam(value = "directQty", required=false) Integer directQty) {
    	
    	String memId = authentication.getName();
    	
    	ordersDTO.setMemId(memId);
    	
    	String orderNo;
    	
    	if(directPrdNo != null) {
    		
    		if(directQty == null || directQty <= 0) {
    			return "redirect:/product/detail/" + directPrdNo;
            }
    		
    		orderNo = orderService.insertDirectOrder(ordersDTO, directPrdNo, directQty, memId);
    	}else {
    		orderNo = orderService.insertOrder(ordersDTO, cartNoList, memId);
    	}
    	
    	model.addAttribute("orderNo", orderNo);
    	
    	return "order/orderComplete";
    }
    
    @GetMapping("/order/list")
    public String orderList(Authentication authentication, Model model) {
    	
    	String memId = authentication.getName();
    	
    	List<OrdersDTO> orderList = orderService.getAllOrders(memId);
    	
    	model.addAttribute("orderList", orderList);
    	
    	return "order/orderList";
    }
    
    @GetMapping("/order/detail/{orderNo}")
    public String orderDetail(@PathVariable String orderNo, Authentication authentication, Model model) {
    	
    	String memId = authentication.getName();
    	
    	Orders order = orderService.getOrderDetail(memId, orderNo);
    	
    	if(order == null) {
    	    return "redirect:/order/list";
    	}
    	
    	List<OrderItem> orderItemList = orderService.getOrderItemList(orderNo);
    	
    	model.addAttribute("order", order);
    	model.addAttribute("orderItemList", orderItemList);
    	
    	return "order/orderDetail";
    }
    
	@GetMapping("/order/direct")
	public String directOrder(Authentication authentication, Model model, @RequestParam String prdNo, @RequestParam int qty) {
		
		String memId = authentication.getName();
	    
	    if(qty <= 0) {
            return "redirect:/product/detail/" + prdNo;
	    }
	    
	    ProductDTO prd = productService.getDetailProduct(prdNo);
	    
	    MemberRequest member = memberService.getMemberInfo(memId);
	    
	    model.addAttribute("prd", prd);
	    model.addAttribute("member", member);
	    model.addAttribute("qty", qty);
	    
	    return "order/orderForm";
	}
}