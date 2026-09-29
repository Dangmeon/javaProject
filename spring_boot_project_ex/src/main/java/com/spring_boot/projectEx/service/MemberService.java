package com.spring_boot.projectEx.service;

import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.spring_boot.projectEx.dao.IMemberDAO;
import com.spring_boot.projectEx.dto.MemberDTO;
import com.spring_boot.projectEx.dto.OrderInfoDTO;
import com.spring_boot.projectEx.dto.OrderProductDTO;

@Service
@Qualifier("MemberService")
public class MemberService implements IMemberService{

	@Autowired
	@Qualifier("IMemberDAO")
	IMemberDAO dao;
	
	@Autowired
	PasswordEncoder pwdEncoder; // BCrypt 해시 encoder 가 주입되도록 config 클래스에서 Bean 생성했음
	
//	@Override
//	public String loginCheck(HashMap<String, Object> map) {
//		return dao.loginCheck(map);
//	}
	
	@Override
	public String loginCheck(HashMap<String, Object> map) {
		String encodedPwd = dao.loginCheck((String)map.get("id")); // 해당 id의 회원이 있으면 암호화된 비밀번호 반환
		String result = "fail";
		if(encodedPwd != null && pwdEncoder.matches((String)map.get("pwd"), encodedPwd)) {
			result = "success";
		}
		return result;
	}

	@Override
	public void insertMember(MemberDTO dto) {
		String encoded = pwdEncoder.encode(dto.getMemPwd()); // 평문 비밀번호를 암호화
		dto.setMemPwd(encoded);
		dao.insertMember(dto);
	}

	@Override
	public int idCheck(String id) {
	    String id_res = dao.idCheck(id);

	    if(id_res != null) {
	        return 1;
	    }

	    return 0;
	}

	@Override
	public MemberDTO memberInfo(String memId) {
		return dao.memberInfo(memId);
	}

	@Override
	public void updateMember(MemberDTO dto) {
		dao.updateMember(dto);
	}

	@Override
	public boolean deleteMember(String id, String pwd) {
		
		String encodedPwd = dao.loginCheck(id);
		
		System.out.println("회원 ID = " + id);
	    System.out.println("암호화 비밀번호 조회됨 = " + (encodedPwd != null));
		
		if(encodedPwd != null && pwdEncoder.matches(pwd, encodedPwd)){
			dao.deleteMember(id);
			return true;
		}
		return false;
	}

	@Override
	public ArrayList<OrderInfoDTO> orderInfo(String memId) {
		return dao.orderInfo(memId);
	}
	
	@Override
	public OrderInfoDTO orderInfoOne(String memId) {
		return dao.orderInfoOne(memId);
	}

	@Override
	public ArrayList<OrderProductDTO> orderProductList(String ordNo) {
		return dao.orderProductList(ordNo);
	}
	
	
	
	

	
}
