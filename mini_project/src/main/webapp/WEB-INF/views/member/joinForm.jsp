<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/join.css'/>">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<c:url value='/js/idCheck.js'/>"></script>
<script src="<c:url value='/js/join.js'/>"></script>
<script src="//t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
<script src="<c:url value='/js/searchZip.js'/>"></script>

</head>
<body>
	<div>
		<jsp:include page="/WEB-INF/views/layouts/header.jsp" />
	</div>

	<section class="join">
		<div class="join-inner">
			<div class="join-text">
				<p>회원가입</p>
			</div>

			<form action="<c:url value='/member/join'/>" method="post"
				class="join-form">
				<div class="group-form">
					<label> <input type="radio" name="memType" value="personal" checked>개인회원</label>
					<hr>

					<div class="form-row">
						<div class="form-label required">아이디</div>
						<div class="form-input-block">
							<div class="id-row">
								<input type="text" name="memId" id="id" placeholder="아이디를 입력해주세요.">
								<button type="button" class="id-check">중복 확인</button>
							</div>
							<span class="input-tip"> 영문소문자 또는 숫자 4~16자로 입력해 주세요.</span>
						</div>
					</div>

					<div class="form-row">
						<div class="form-label required">비밀번호</div>
						<div class="form-input-block">
							<input type="password" name="memPwd" id="pwd" placeholder="비밀번호를 입력해주세요."> 
							<span class="input-tip"> 대소문자/숫자/특수문자 중 2가지 이상 조합, 10자~16자</span>
						</div>
					</div>

					<div class="form-row">
						<div class="form-label required">비밀번호 확인</div>
						<div class="form-input-block">
							<input type="password" id="pwdCheck" placeholder="비밀번호를 다시 입력해주세요.">
							<span class="input-tip"></span>
						</div>
					</div>

					<div class="form-row">
						<div class="form-label required">이메일</div>
						<div class="form-input-block">
							<input type="text" name="memEmail" id="email" placeholder="이메일을 입력해주세요.">
							<span class="input-tip"></span>
						</div>
					</div>

					<div class="form-row">
						<div class="form-label required">전화번호</div>
						<div class="form-input-block ph">
							<input type="text" name="hp1" id="hp1"> - 
							<input type="text" name="hp2" id="hp2"> - 
							<input type="text" name="hp3" id="hp3">
							<span class="input-tip"></span>
						</div>
					</div>

					<div class="form-row">
						<div class="form-label required">주소</div>
						<div class="form-input-block zipcode-group">
							<div class="zipcode-row">
								<input type="text" name="memZipcode" id="memZipcode" readonly placeholder="우편번호">
								<button type="button" class="zipcode-btn">주소검색</button>
							</div>
							<input type="text" name="memAddress1" id="memAddress1" placeholder="기본주소"> 
							<input type="text" name="memAddress2" id="memAddress2" placeholder="나머지 주소">
							<span class="input-tip"></span>
						</div>
					</div>
				</div>
			
				<button type="submit" class="join-btn">가입하기</button>
			</form>
			
			<br>
			<div class="down-text">
				이미 계정이 있으신가요? <a href="<c:url value='/member/loginForm'/>"
					class="login-redirect">로그인</a>
			</div>
		</div>
	</section>
	
	<div class="modal">
		<div class="modal-content">
			<p class="modal-message"></p>
			<button type="button" class="modal-confirm-btn">확인</button>
		</div>
	</div>

</body>
</html>