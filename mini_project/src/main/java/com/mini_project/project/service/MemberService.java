package com.mini_project.project.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mini_project.project.dto.MemberRequest;
import com.mini_project.project.entity.Member;
import com.mini_project.project.entity.Orders;
import com.mini_project.project.jwt.JWTService;
import com.mini_project.project.repository.CartRepository;
import com.mini_project.project.repository.MemberRepository;
import com.mini_project.project.repository.OrderItemRepository;
import com.mini_project.project.repository.OrdersRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
	
	private final MemberRepository memberRepository;
	private final PasswordEncoder passwordEncoder;
	private final OrdersRepository ordersRepository;
	private final OrderItemRepository orderItemRepository;
	private final CartRepository cartRepository;
	private final JWTService jwtService;
	private final AuthenticationManager authenticationManager;
	
//	public String login(String memId, String memPwd) {
//		
//		Member member = memberRepository.findById(memId).orElse(null);
//		
//		if(member == null) {
//			return "noMember";
//		}
//		
//		if(!passwordEncoder.matches(memPwd, member.getMemPwd())) {
//			return "wrongPwd";
//		}
//		
//		return "success";
//	}
	
	public String getToken(String memId, String memPwd) {
		
		UsernamePasswordAuthenticationToken creds = new UsernamePasswordAuthenticationToken(memId, memPwd);
		Authentication auth = authenticationManager.authenticate(creds);
		
		return jwtService.getToken(auth.getName());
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
	            .memJoinDate(LocalDate.now())
	            .memRole("USER")
	            .build();
	    
	    memberRepository.save(member);
		
		return true;
	}
	
	public boolean idCheck(String memId) {
		return !memberRepository.existsById(memId);
	}


	public MemberRequest getMemberInfo(String memId) {
		
		Member member = memberRepository.findById(memId).orElse(null);
		
		if(member == null) {
			return null;
		}
		
		return MemberRequest.fromEntity(member);
	}


	public boolean updateMember(MemberRequest request) {
		
		Member member = memberRepository.findById(request.getMemId()).orElse(null);

	    if(member == null) {
	        return false;
	    }

	    String memHp = request.getHp1() + "-" + request.getHp2() + "-" + request.getHp3();

	    member.setMemEmail(request.getMemEmail());
	    member.setMemHp(memHp);
	    member.setMemZipcode(request.getMemZipcode());
	    member.setMemAddress1(request.getMemAddress1());
	    member.setMemAddress2(request.getMemAddress2());
	    
	    if(request.getMemPwd() != null && !request.getMemPwd().isEmpty()) {
	    	
	    	String encodedPwd = passwordEncoder.encode(request.getMemPwd());
	    	
	    	member.setMemPwd(encodedPwd);
	    }

	    memberRepository.save(member);

	    return true;
	}
	
	@Transactional
	public boolean deleteMember(String memId, String memPwd) {
		
		Member member = memberRepository.findById(memId).orElse(null);
		
		if(member == null) {
	        return false;
	    }
		
		if(!passwordEncoder.matches(memPwd, member.getMemPwd())) {
			return false;
		}
		
		List<Orders> orderList = ordersRepository.findByMemId(memId);
		
		for(Orders order : orderList) {
			
			orderItemRepository.deleteByOrderNo(order.getOrderNo());
			ordersRepository.deleteById(order.getOrderNo());
		}
		
		cartRepository.deleteByMemId(memId);
		
		memberRepository.deleteById(memId);
		
		return true;
	}

}
