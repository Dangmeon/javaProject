package com.mini_project.project.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mini_project.project.dto.MemberRequest;
import com.mini_project.project.dto.MemberResponse;
import com.mini_project.project.entity.Member;
import com.mini_project.project.entity.Orders;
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


	public MemberRequest getMemberInfo(String memId) {
		
		Member member = memberRepository.findById(memId).orElse(null);
		
		if(member == null) {
			return null;
		}
		
		String[] hp = member.getMemHp().split("-");
		
		return MemberRequest.builder()
				.memId(member.getMemId())
				.memEmail(member.getMemEmail())
				.memAddress1(member.getMemAddress1())
				.memAddress2(member.getMemAddress2())
				.memZipcode(member.getMemZipcode())
				.hp1(hp[0])
				.hp2(hp[1])
				.hp3(hp[2])
				.build();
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
		}
		
		for(Orders order : orderList) {
			
			ordersRepository.deleteById(order.getOrderNo());
		}
		
		cartRepository.deleteByMemId(memId);
		
		memberRepository.deleteById(memId);
		
		return true;
	}

}
