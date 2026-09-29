package com.spring_boot.projectEx.controller;

import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.spring_boot.projectEx.dto.MemberDTO;
import com.spring_boot.projectEx.dto.OrderInfoDTO;
import com.spring_boot.projectEx.dto.OrderProductDTO;
import com.spring_boot.projectEx.service.IMemberService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MemberController {
	
	@Autowired
	@Qualifier("MemberService")
	IMemberService memService;

	// 로그인 폼 요청
	@GetMapping("/member/loginForm")
	public String loginForm() {
		return "member/loginForm";
	}

//	// 로그인 처리
//	@ResponseBody
//	@PostMapping("/member/login")
//	public String loginCheck(@RequestParam HashMap<String, Object> param, HttpSession session) {
//		String memId = memService.loginCheck(param);
//		String result = "fail";
//		// 로그인 성공시 session 속성 추가 -> 로그인 유지
//		if(memId != null) {
//			session.setAttribute("sid", memId);
//			result = "success";
//		}
//		return result;
//	}
	
	// 로그인 처리
	@ResponseBody
	@PostMapping("/member/login")
	public String loginCheck(@RequestParam HashMap<String, Object> param, HttpSession session) {
		String result = memService.loginCheck(param);
		// 로그인 성공시 session 속성 추가 -> 로그인 유지
		if(result == "success") {
			session.setAttribute("sid", param.get("id"));
		}
		return result;
	}
	
	@GetMapping("/member/logout")
	public String userLogout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
	
	// 회원가입 폼 요청
	@GetMapping("/member/joinForm")
	public String joinForm() {
		return "member/joinForm";
	}
	
	// ID 중복 체크
	@ResponseBody
	@GetMapping("/member/idCheck")
	public int idCheck(@RequestParam String id) {
		return memService.idCheck(id);
	}
	
	// 회원가입
	@PostMapping("/member/join")
	public String join(MemberDTO dto,
						@RequestParam("memHp1") String memHp1,
				        @RequestParam("memHp2") String memHp2,
				        @RequestParam("memHp3") String memHp3) {
		
		String memHp = memHp1 + "-" + memHp2 + "-" + memHp3;
		dto.setMemHp(memHp);
		memService.insertMember(dto); // 회원가입 완료 후
		return "redirect:/member/loginForm"; //로그인 폼 요청
	}
	
	// 마이페이지
	@GetMapping("/member/myPage")
	public String myPage() {
		return "member/myPage";
	}
	
	// 회원정보 수정
	@GetMapping("/member/updateForm")
	public String updateform(HttpSession session, Model model) {
		String memId = (String) session.getAttribute("sid");
		
		System.out.println("세션 아이디 = " + memId);
		
		MemberDTO dto = memService.memberInfo(memId);
		
		System.out.println("이름 = " + dto.getMemName());
	    System.out.println("이메일 = " + dto.getMemEmail());
		
		model.addAttribute("dto", dto);
		
		if(dto.getMemHp() != null) {
	        String[] hp = dto.getMemHp().split("-");

	        model.addAttribute("memHp1", hp[0]);
	        model.addAttribute("memHp2", hp[1]);
	        model.addAttribute("memHp3", hp[2]);
	    }
		
		return "member/updateForm";
	}
	
	@PostMapping("/member/update")
	public String updateMember(MemberDTO dto,
	                           @RequestParam("memHp1") String memHp1,
	                           @RequestParam("memHp2") String memHp2,
	                           @RequestParam("memHp3") String memHp3) {

	    String memHp = memHp1 + "-" + memHp2 + "-" + memHp3;
	    dto.setMemHp(memHp);
	    
	    System.out.println("수정 아이디 = " + dto.getMemId());
	    System.out.println("수정 이름 = " + dto.getMemName());
	    System.out.println("수정 전화번호 = " + dto.getMemHp());
	    System.out.println("수정 이메일 = " + dto.getMemEmail());

	    memService.updateMember(dto);

	    return "redirect:/member/myPage";
	}
	
	
	// 회원탈퇴
	@GetMapping("/member/deleteForm")
	public String deleteForm() {
		return "member/deleteForm";
	}
	
	@ResponseBody
	@PostMapping("/member/delete")
	public String delete(@RequestParam("memPwd") String memPwd, HttpSession session) {
		
		String memId = (String) session.getAttribute("sid");
		
		boolean result = memService.deleteMember(memId, memPwd);
		
		System.out.println("입력한 비밀번호 = " + memPwd);
		
		if(result) {
			session.invalidate();
			return "success";
		}
		
		return "fail";
	}
	
	// 회원 정보
	@GetMapping("/member/memberInfo")
	public String memberInfo(HttpSession session, Model model) {
		
		String memId = (String) session.getAttribute("sid");
		
		MemberDTO dto = memService.memberInfo(memId);
		
		model.addAttribute("dto", dto);
		
		return "member/memberInfo";
	}
	
	@GetMapping("/member/orderList")
	public String orderList(HttpSession session, Model model) {
		
		String memId = (String) session.getAttribute("sid");
		
		ArrayList<OrderInfoDTO> ordList = memService.orderInfo(memId);
		
		model.addAttribute("ordList", ordList);
		
		return "member/orderList";
	}
	
	@GetMapping("/member/orderDetail/{ordNo}")
	public String orderDetail(@PathVariable String ordNo, Model model) {
		
		OrderInfoDTO ordDto = memService.orderInfoOne(ordNo);
		
		ArrayList<OrderProductDTO> prdDto = memService.orderProductList(ordNo);
		
		System.out.println("ordNo = " + ordNo);
		System.out.println("productList = " + prdDto);
		
		model.addAttribute("order", ordDto);
		model.addAttribute("productList", prdDto);
		
		return "member/orderDetail";
	}
	
}
