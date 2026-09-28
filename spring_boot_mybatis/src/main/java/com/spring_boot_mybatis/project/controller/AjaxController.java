package com.spring_boot_mybatis.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class AjaxController {
	
	// 로그인 폼 열기
	@GetMapping("/loginForm")
	public String loginForm() {
		return "ajax/loginForm";
	}
	
	// 로그인 폼 열기 - 로그인 2로 로그인 진행 후 다른 화면으로 전환
	@GetMapping("/loginForm2")
	public String loginForm2() {
		return "ajax/loginForm2";
	}
	
	// 로그인 처리
	@ResponseBody // 메소드의 return 갑을 ResponseBody에 포함해서 응답
	@PostMapping("/login")
	public String loginCheck(@RequestParam("id") String id,
											@RequestParam("pw") String pw) {
		String result="";
		if(id.equals("abcd") && pw.equals("1234")) {
			result="success";
		}
		else {
			result="fail";
		}
		return result; // 반환값은 view 페이지 이름으로 약속되어 있음
		// result 변수에 젖아된 값 그대로 반환(클라이언트에게 응답)하려면? 메소드에 @ResponseBody 추가
	}
}
