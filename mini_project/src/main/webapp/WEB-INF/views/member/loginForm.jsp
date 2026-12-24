<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인</title>
<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/login.css'/>">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<c:url value='/js/login.js'/>"></script>
</head>
<body>
	<div>
		<jsp:include page="/WEB-INF/views/layouts/header.jsp" />
	</div>
	<section class="login">
		<form action="<c:url value='/member/login'/>" method="post" class="login-form">
			<div class="login-inner">
				<div class="login-text">
					<p>로그인</p>
				</div>
				<div class="login-input">
					<input type="text" name="memId" id="id" placeholder="아이디">
					<input type="password" name="memPwd" id="pwd" placeholder="비밀번호">
					<span class="login-tip"></span>
				</div>

				<div>
					<button type="submit" class="login-btn">로그인</button>
					<div class="login-sub-btn">
						아이디 찾기 | 비밀번호 찾기 <a href="<c:url value='/member/joinForm'/>" class="join">회원가입</a>
					</div>
				</div>
			</div>
		</form>
	</section>

	<div class="modal">
		<div class="modal-content">
			<p class="modal-message"></p>
			<button type="button" class="modal-confirm-btn">확인</button>
		</div>
	</div>
	
</body>
</html>