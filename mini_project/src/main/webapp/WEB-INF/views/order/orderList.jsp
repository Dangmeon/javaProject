<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>주문내역</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/orderList.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

</head>
<body>

	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="order-list">
		<div class="order-list-inner">
			<div class="order-list-title">
				<h1>ORDER HISTORY</h1>
				<p>주문하신 내역을 확인할 수 있습니다.</p>
			</div>

			<c:if test="${empty orderList}">
				<div class="empty-order">
					<p>주문 내역이 없습니다.</p>
					<a href="<c:url value='/product/list'/>">쇼핑하러 가기</a>
				</div>
			</c:if>

			<c:if test="${not empty orderList}">
				<div class="order-header">
					<div>주문번호</div>
					<div>주문일자</div>
					<div>받는사람</div>
					<div>결제수단</div>
					<div>상태</div>
				</div>

				<div class="order-list-body">
					<c:forEach var="order" items="${orderList}">
						<div class="order-row">
							<div class="order-no-area">
								<a href="<c:url value='/order/detail/${order.orderNo}'/>" class="order-detail-btn">상세</a> 
								<span class="order-no">${order.orderNo} </span>
							</div>
							<div>${order.orderDate}</div>
							<div>${order.orderReceiver}</div>
							<div>${order.orderPay}</div>
							<div class="order-status">${order.orderStatus}</div>
						</div>
					</c:forEach>

				</div>
			</c:if>
			
			<div class="order-info-buttons">
				<a href="<c:url value='/member/myPage'/>">마이페이지</a> 
			</div>
		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />

</body>
</html>