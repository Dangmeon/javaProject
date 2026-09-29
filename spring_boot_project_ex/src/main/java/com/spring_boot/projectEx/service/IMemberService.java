package com.spring_boot.projectEx.service;

import java.util.ArrayList;
import java.util.HashMap;

import com.spring_boot.projectEx.dto.MemberDTO;
import com.spring_boot.projectEx.dto.OrderInfoDTO;
import com.spring_boot.projectEx.dto.OrderProductDTO;

public interface IMemberService {
	
	public String loginCheck(HashMap<String, Object> map);
	
	public void insertMember(MemberDTO dto);
	
	public int idCheck(String id);

	MemberDTO memberInfo(String memId);
	
	public void updateMember(MemberDTO dto);

	public boolean deleteMember(String id, String pwd);

	ArrayList<OrderInfoDTO> orderInfo(String memId);
	
	OrderInfoDTO orderInfoOne(String memId);

	ArrayList<OrderProductDTO> orderProductList(String ordNo);

}
