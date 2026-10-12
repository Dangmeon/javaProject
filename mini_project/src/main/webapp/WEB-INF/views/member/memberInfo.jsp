<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원정보</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/memberInfo.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

</head>

<body>

	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="member-info">
		<div class="member-info-inner">
			<div class="member-info-title">
				<h1>MEMBER INFORMATION</h1>
				<p>회원님의 정보를 확인할 수 있습니다.</p>
			</div>

			<div class="member-info-box">
				<div class="info-row">
					<span class="info-label">아이디</span> <span class="info-value">${member.memId}</span>
				</div>

				<div class="info-row">
					<span class="info-label">이메일</span> <span class="info-value">${member.memEmail}</span>
				</div>

				<div class="info-row">
					<span class="info-label">전화번호</span> <span class="info-value">${member.hp1}-${member.hp2}-${member.hp3} </span>
				</div>

				<div class="info-row">
					<span class="info-label">우편번호</span> <span class="info-value">${member.memZipcode}</span>
				</div>

				<div class="info-row">
					<span class="info-label">주소</span> <span class="info-value">${member.memAddress1} ${member.memAddress2} </span>
				</div>

			</div>

			<div class="member-info-buttons">
				<a href="<c:url value='/member/myPage'/>">마이페이지</a> 
				<a href="<c:url value='/member/updateForm'/>" class="update-btn">회원정보 수정</a>
			</div>
		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />

</body>

</html>