package com.mini_project.project.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mini_project.project.dto.MemberRequest;
import com.mini_project.project.dto.MemberResponse;
import com.mini_project.project.entity.Member;
import com.mini_project.project.repository.MemberRepository;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
	
	private final MemberRepository memberRepository;
	private final PasswordEncoder passwordEncoder;
	
	public MemberResponse login(String memId, String memPwd) {
		
		Member member = memberRepository.findById(memId).orElse(null);
		
		if(member == null) {
			return null;
		}
		
		if(!passwordEncoder.matches(memPwd, member.getMemPwd())) {
			return null;
		}
		
		return MemberResponse.builder()
				.memId(member.getMemId())
				.build();
	}
	
	
	public boolean signUp(MemberRequest request){
		
		if(memberRepository.existsById(request.getMemId())) {
			return false;
		}
		
		String encodedPwd = passwordEncoder.encode(request.getMemPwd());
		
		String memHp = request.getHp1() + "-" + request.getHp2()+ "-" + request.getHp3();
		
	    Member member = Member.builder()
	            .memId(request.getMemId())
	            .memPwd(encodedPwd)
	            .memEmail(request.getMemEmail())
	            .memHp(memHp)
	            .memZipcode(request.getMemZipcode())
	            .memAddress1(request.getMemAddress1())
	            .memAddress2(request.getMemAddress2())
	            .build();
	    
	    memberRepository.save(member);
		
		return true;
	}
	
	public boolean idCheck(String memId) {
		return !memberRepository.existsById(memId);
	}
}
