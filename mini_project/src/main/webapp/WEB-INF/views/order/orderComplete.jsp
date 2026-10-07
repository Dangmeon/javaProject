<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>주문 완료</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/orderComplete.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

</head>

<body>

	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="order-complete">
		<div class="complete-inner">
			<div class="complete-icon">✓</div>
			<h1>주문이 완료되었습니다.</h1>
			<p class="complete-message">
				주문해주셔서 감사합니다.<br> 주문하신 상품을 정성껏 준비하겠습니다.
			</p>

			<div class="order-number">
				<span>주문번호</span> <strong> ${orderNo} </strong>
			</div>

			<div class="complete-guide">
				<p>주문 내역은 마이페이지에서 확인하실 수 있습니다.</p>
			</div>

			<div class="complete-buttons">
				<a href="<c:url value='/product/list'/>" class="shopping-btn">
					쇼핑 계속하기 </a> <a href="<c:url value='/order/list'/>"
					class="order-list-btn"> 주문내역 보기 </a>
			</div>

		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />

</body>
</html>