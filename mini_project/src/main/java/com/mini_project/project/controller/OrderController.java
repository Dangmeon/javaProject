package com.mini_project.project.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mini_project.project.dto.CartDTO;
import com.mini_project.project.dto.MemberRequest;
import com.mini_project.project.dto.OrdersDTO;
import com.mini_project.project.service.CartService;
import com.mini_project.project.service.OrderService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final CartService cartService;
    private final OrderService orderService;

    @PostMapping("/orderForm")
    public String orderForm(
            @RequestParam("cartNo") List<String> cartNoList,
            HttpSession session,
            Model model) {

        String memId = (String) session.getAttribute("sid");

        MemberRequest member = cartService.getMemberInfo(memId);

        List<CartDTO> orderList =
                cartService.getCartListByCartNo(cartNoList);

        model.addAttribute("member", member);
        model.addAttribute("orderList", orderList);

        return "order/orderForm";
    }
    
    @PostMapping("/orderComplete")
    public String orderComplete(OrdersDTO ordersDTO, HttpSession session, Model model, @RequestParam("cartNo") List<String> cartNoList) {
    	
    	String memId = (String) session.getAttribute("sid");
    	
    	ordersDTO.setMemId(memId);
    	
    	String orderNo = orderService.insertOrder(ordersDTO, cartNoList, memId);
    	
    	model.addAttribute("orderNo", orderNo);
    	
    	return "order/orderComplete";
    }
    
    @GetMapping("/order/list")
    public String orderList(HttpSession session, Model model) {
    	
    	String memId = (String) session.getAttribute("sid");
    	
    	if(memId == null) {
    		return "redirect:/member/login";
    	}
    	
    	List<OrdersDTO> orderList = orderService.getAllOrders(memId);
    	
    	model.addAttribute("orderList", orderList);
    	
    	return "order/orderList";
    }
}