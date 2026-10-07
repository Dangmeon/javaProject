package com.mini_project.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mini_project.project.dto.MemberRequest;
import com.mini_project.project.dto.MemberResponse;
import com.mini_project.project.service.MemberService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {
	
	private final MemberService memberService;
	
	@GetMapping("/loginForm")
	public String loginForm() {
		return "member/loginForm";
	}
	
	@GetMapping("/joinForm")
	public String joinForm() {
		return "member/joinForm";
	}
	
	@ResponseBody
	@PostMapping("/login")
	public MemberResponse login(String memId, String memPwd, HttpSession session) {
		MemberResponse member = memberService.login(memId, memPwd);
		
		if(member != null) {
			session.setAttribute("sid", member.getMemId());
		}
		
		return member;
	}
	
	@ResponseBody
	@PostMapping("/join")
	public boolean signUp(MemberRequest request) {
		return memberService.signUp(request);
	}
	
	@ResponseBody
	@GetMapping("/idCheck")
	public boolean idCheck(String memId) {
	    return memberService.idCheck(memId);
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		
		return "redirect:/";
	}
	
	@GetMapping("/myPage")
	public String myPage(HttpSession session, Model model) {
		
		String memId = (String) session.getAttribute("sid");
		
		if(memId == null) {
			return "redirect:/member/loginForm";
		}
		
		MemberRequest member = memberService.getMemberInfo(memId);
		
		model.addAttribute("member", member);
		
		return "member/myPage";
	}
	
	@GetMapping("/updateForm")
	public String updateForm(HttpSession session, Model model) {

	    String memId = (String) session.getAttribute("sid");

	    if(memId == null) {
	        return "redirect:/member/loginForm";
	    }

	    MemberRequest member = memberService.getMemberInfo(memId);

	    model.addAttribute("member", member);

	    return "member/updateForm";
	}
	
	@ResponseBody
	@PostMapping("/update")
	public boolean updateMember(HttpSession session, MemberRequest request) {
		
		String memId = (String) session.getAttribute("sid");
		
		request.setMemId(memId);
		
		return memberService.updateMember(request);
	}
	
	@ResponseBody
	@DeleteMapping("/delete")
	public boolean deleteMember(String memPwd, HttpSession session) {
		
		String memId = (String) session.getAttribute("sid");
		
		if (memId == null) {
			return false;
		}
		
		boolean result = memberService.deleteMember(memId, memPwd);
		
		if(result) {
			session.invalidate();
		}

		return result;
	}
	
	
}
