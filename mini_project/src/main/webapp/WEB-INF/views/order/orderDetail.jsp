<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>주문 상세</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/orderDetail.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

</head>
<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="order-detail">
		<div class="order-detail-inner">
			<div class="order-detail-title">
				<h1>ORDER DETAIL</h1>
				<p>주문 상세정보를 확인할 수 있습니다.</p>
			</div>

			<div class="order-info">
				<div class="info-row">
					<span>주문번호</span> <strong>${order.orderNo}</strong>
				</div>

				<div class="info-row">
					<span>주문일</span> <strong>${order.orderDate}</strong>
				</div>

				<div class="info-row">
					<span>받는 분</span> <strong>${order.orderReceiver}</strong>
				</div>

				<div class="info-row">
					<span>연락처</span> <strong>${order.orderPh}</strong>
				</div>

				<div class="info-row">
					<span>주소</span> <strong> ${order.orderZipCode}
						${order.orderAddress1} ${order.orderAddress2} </strong>
				</div>

				<div class="info-row">
					<span>결제수단</span> <strong>${order.orderPay}</strong>
				</div>

				<div class="info-row">
					<span>주문상태</span> <strong>${order.orderStatus}</strong>
				</div>

			</div>

			<div class="order-product-title">
				<h2>주문 상품</h2>
			</div>

			<div class="order-product-list">
				<c:forEach var="item" items="${orderItemList}">
					<div class="order-product-row">
						<div>
							상품번호 <strong>${item.prdNo}</strong>
						</div>

						<div>
							수량 <strong>${item.orderQty}</strong>
						</div>

						<div>
							주문가격 
							<strong> 
								<fmt:formatNumber value="${item.orderPrice}" pattern="#,###"/>원
							</strong>
						</div>
					</div>
				</c:forEach>
			</div>

			<div class="order-detail-buttons">
				<a href="<c:url value='/order/list'/>">주문목록</a>
			</div>
		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />
</body>

</html>