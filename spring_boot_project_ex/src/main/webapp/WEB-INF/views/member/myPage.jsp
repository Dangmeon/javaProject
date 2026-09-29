<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인</title>
<c:import url="/WEB-INF/views/layout/head.jsp"/>
<script type="text/javascript" src="<c:url value='/js/login.js'/>"></script>
</head>
<body>
	<div id="wrap">
		<!-- top -->
		<c:import url="/WEB-INF/views/layout/top.jsp"/>
		
		<section>
		<!-- content -->
		 <h1 id="title">마이페이지</h1>
		 	<a href="<c:url value='/member/memberInfo'/>">본인정보 확인</a>
		 	
			<a href="<c:url value='/member/updateForm'/>">회원정보 수정</a>

			<a href="<c:url value='/member/deleteForm'/>">회원탈퇴</a>
			
			<a href="<c:url value='/member/orderList'/>">주문내역 확인</a>
		</section>
		
		<c:import url="/WEB-INF/views/layout/bottom.jsp"/>
	</div>
</body>
</html>