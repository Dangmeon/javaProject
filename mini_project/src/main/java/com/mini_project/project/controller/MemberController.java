package com.mini_project.project.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mini_project.project.dto.MemberRequest;
import com.mini_project.project.service.MemberService;

import jakarta.servlet.http.HttpServletResponse;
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
	
//	@ResponseBody
//	@PostMapping("/login")
//	public String login(@RequestParam String memId, @RequestParam String memPwd, HttpSession session) {
//		
//		String result = memberService.login(memId, memPwd);
//		
//		if("success".equals(result)) {
//
//	        session.setAttribute("sid", memId);
//	        
//	    }
//	
//		return result;
//	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(
	        MemberRequest request,
	        HttpServletResponse response) {

	    String token = memberService.getToken(
	        request.getMemId(),
	        request.getMemPwd()
	    );

	    ResponseCookie cookie = ResponseCookie.from("token", token)
	            .httpOnly(true)
	            .secure(false)      // 로컬은 false, HTTPS 배포 시 true
	            .sameSite("Lax")
	            .path("/")
	            .maxAge(60 * 60)  
	            .build();

	    response.addHeader(
	        HttpHeaders.SET_COOKIE,
	        cookie.toString()
	    );

	    return ResponseEntity.ok().build();
	}
	
	@ResponseBody
	@PostMapping("/join")
	public boolean signUp(MemberRequest request) {
		return memberService.signUp(request);
	}
	
	@ResponseBody
	@GetMapping("/idCheck")
	public boolean idCheck(@RequestParam String memId) {
	    return memberService.idCheck(memId);
	}
	
//	@GetMapping("/logout")
//	public String logout(HttpSession session) {
//		session.invalidate();
//		
//		return "redirect:/";
//	}
	
	@GetMapping("/logout")
	public String logout(HttpServletResponse response) {

	    ResponseCookie cookie = ResponseCookie.from("token", "")
	            .httpOnly(true)
	            .secure(false)
	            .sameSite("Lax")
	            .path("/")
	            .maxAge(0)
	            .build();

	    response.addHeader(
	        HttpHeaders.SET_COOKIE,
	        cookie.toString()
	    );

	    return "redirect:/";
	}
	
	@ResponseBody
	@GetMapping("/authCheck")
	public boolean authCheck(Authentication authentication) {
	    return authentication != null && authentication.isAuthenticated();
	}
	
	@GetMapping("/myPage")
	public String myPage(Authentication authentication, Model model) {
		
		String memId = authentication.getName();
		
		MemberRequest member = memberService.getMemberInfo(memId);
		
		model.addAttribute("member", member);
		
		return "member/myPage";
	}
	
	@GetMapping("/info")
	public String memberInfo(Authentication authentication, Model model) {
		
		String memId = authentication.getName();

	    MemberRequest member = memberService.getMemberInfo(memId);
	    
	    model.addAttribute("member", member);
	    
	    return "member/memberInfo";
	}
	
	@GetMapping("/updateForm")
	public String updateForm(Authentication authentication, Model model) {

		String memId = authentication.getName();

	    MemberRequest member = memberService.getMemberInfo(memId);

	    model.addAttribute("member", member);

	    return "member/updateForm";
	}
	
	@ResponseBody
	@PostMapping("/update")
	public boolean updateMember(Authentication authentication, MemberRequest request) {
		
		String memId = authentication.getName();
		
		request.setMemId(memId);
		
		return memberService.updateMember(request);
	}
	
	@ResponseBody
	@DeleteMapping("/delete")
	public boolean deleteMember(
	        @RequestParam String memPwd,
	        Authentication authentication,
	        HttpServletResponse response) {

	    String memId = authentication.getName();

	    boolean result = memberService.deleteMember(memId, memPwd);

	    if(result) {

	        ResponseCookie cookie = ResponseCookie.from("token", "")
	                .httpOnly(true)
	                .secure(false)
	                .sameSite("Lax")
	                .path("/")
	                .maxAge(0)
	                .build();

	        response.addHeader(
	                HttpHeaders.SET_COOKIE,
	                cookie.toString()
	        );
	    }

	    return result;
	}
	
	
}
