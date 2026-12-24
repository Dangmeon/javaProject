<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>마이페이지</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/myPage.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<c:url value='/js/myPage.js'/>"></script>
</head>
<body>

	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="mypage">
		<div class="mypage-inner">
			<aside class="mypage-menu">
				<div class="member-info">
					<strong>${member.memId}님</strong>
					<p>MEMBER</p>
				</div>
				<h3>MY SHOP</h3>
				<a href="<c:url value='/order/list'/>"> 주문내역 </a> 
				<a href="<c:url value='/product/cart/list'/>"> 장바구니 </a>
				<div class="menu-line"></div>
				<a href="<c:url value='/member/info'/>">회원정보 조회</a> 
				<a href="<c:url value='/member/updateForm'/>">회원정보 수정</a>
				<button type="button" class="delete-member-btn">회원탈퇴</button>
			</aside>


			<div class="mypage-content">
				<h1>MY PAGE</h1>
				<div class="order-status-box">

					<div class="status-item">
						<strong>5</strong> <span>결제완료</span>
					</div>

					<div class="status-arrow">›</div>

					<div class="status-item">
						<strong>0</strong> <span>배송준비중</span>
					</div>

					<div class="status-arrow">›</div>

					<div class="status-item">
						<strong>0</strong> <span>배송중</span>
					</div>

					<div class="status-arrow">›</div>

					<div class="status-item">
						<strong>0</strong> <span>배송완료</span>
					</div>
				</div>


				<div class="recent-order">
					<div class="recent-title">
						<h2>최근 주문상품</h2>
						<a href="<c:url value='/order/list'/>"> 더보기 &gt; </a>
					</div>

					<!-- 최근 주문상품 출력 - 어케하는겨 -->

				</div>
			</div>
		</div>
	</section>

	<div class="delete-modal">
		<div class="delete-modal-content">
			<h3 class="delete-modal-title">회원탈퇴</h3>
			<p class="delete-modal-message">탈퇴를 위해 비밀번호를 입력해주세요.</p>
			<div class="form-input-block">
				<input type="password" id="deletePwd" placeholder="비밀번호">
				<span class="input-tip"></span>
			</div>
			<div class="delete-modal-buttons">
				<button type="button" class="delete-cancel-btn">취소</button>
				<button type="button" class="delete-confirm-btn">탈퇴하기</button>
			</div>
		</div>
	</div>
	
	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />

</body>
</html>