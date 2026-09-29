package com.spring_boot.projectEx.dao;

import java.util.ArrayList;
import java.util.HashMap;

import com.spring_boot.projectEx.dto.MemberDTO;
import com.spring_boot.projectEx.dto.OrderInfoDTO;
import com.spring_boot.projectEx.dto.OrderProductDTO;

public interface IMemberDAO {
	
	//public String loginCheck(HashMap<String, Object> map);
	
	public String loginCheck(String id); // id 의 레코드가 있으면 해당 레코드의 비밀번호를 반환
	
	public void insertMember(MemberDTO dto);
	
	public String idCheck(String id);
	
	MemberDTO memberInfo(String memId);
	
	public void updateMember(MemberDTO dto);

	public void deleteMember(String id);

	ArrayList<OrderInfoDTO> orderInfo(String memId);
	
	OrderInfoDTO orderInfoOne(String memId);
	
	ArrayList<OrderProductDTO> orderProductList(String ordNo);

}
