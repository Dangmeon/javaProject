<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원정보 수정</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/join.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<c:url value='/js/update.js'/>"></script>
<script src="//t1.daumcdn.net/mapjsapi/bundle/postcode/prod/postcode.v2.js"></script>
<script src="<c:url value='/js/searchZip.js'/>"></script>

</head>
<body>

	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />
	
	<section class="join">
		<div class="join-inner">
			<div class="join-text">
				<p>회원 정보 수정</p>
			</div>

			<form id="updateForm" action="<c:url value='/member/update'/>" method="post" class="join-form">
				<div class="group-form">
					<label> 
						<input type="radio" name="memType" value="personal"checked> 개인회원
					</label>
					<hr>
					<div class="form-row">
						<div class="form-label required">아이디</div>
						<div class="form-input-block">
							<div class="id-row">
								<input type="text" name="memId" id="id" value="${member.memId}" readonly>
							</div>
						</div>
					</div>

					<div class="form-row">
						<div class="form-label required">비밀번호</div>
						<div class="form-input-block">
							<input type="password" id="pwd" name="memPwd" placeholder="새 비밀번호"> 
							<input type="password" id="pwdCheck" placeholder="비밀번호 확인">
							<span class="pwd-tip"></span>
						</div>
					</div>

					<div class="form-row">
						<div class="form-label required">이메일</div>
						<div class="form-input-block">
							<input type="text" name="memEmail" id="email" value="${member.memEmail}" placeholder="이메일을 입력해주세요."> 
							<span class="input-tip"></span>
						</div>
					</div>

					<div class="form-row">
						<div class="form-label required">전화번호</div>
						<div class="form-input-block ph">
							<input type="text" name="hp1" id="hp1" value="${member.hp1}">
							- <input type="text" name="hp2" id="hp2" value="${member.hp2}">
							- <input type="text" name="hp3" id="hp3" value="${member.hp3}">
							<span class="input-tip"></span>
						</div>
					</div>

					<div class="form-row">
						<div class="form-label required">주소</div>
						<div class="form-input-block zipcode-group">
							<div class="zipcode-row">
								<input type="text" name="memZipcode" id="memZipcode"
									value="${member.memZipcode}" readonly placeholder="우편번호">
								<button type="button" class="zipcode-btn">주소검색</button>
							</div>
							
							<input type="text" name="memAddress1" id="memAddress1"
								value="${member.memAddress1}" placeholder="기본주소" readonly>
							<input type="text" name="memAddress2" id="memAddress2"
								value="${member.memAddress2}" placeholder="나머지 주소"> 
							<span class="input-tip"></span>
						</div>
					</div>
				</div>
				
				<button type="submit" class="join-btn">수정하기</button>
			</form>
			<br>
			<div class="down-text">
				<a href="<c:url value='/member/myPage'/>" class="login-redirect">마이페이지로 돌아가기</a>
			</div>
		</div>
	</section>

	<div class="update-modal">
		<div class="update-modal-content">
			<p>회원정보가 수정되었습니다.</p>
			<button type="button" class="update-modal-btn">확인</button>
		</div>
	</div>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />


</body>
</html>