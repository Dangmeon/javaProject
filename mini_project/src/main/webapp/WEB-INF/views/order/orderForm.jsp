<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>주문서</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/order.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<c:url value='/js/order.js'/>"></script>
</head>

<body>

	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="order">
		<div class="order-inner">

			<div class="order-title">
				<h1>ORDER</h1>
				<p>주문 정보를 확인해주세요.</p>
			</div>

			<form id="orderInsertForm" action="<c:url value='/orderComplete'/>" method="post">
				<div class="order-layout">
					<div class="order-left">
						<div class="order-section">
							<h2>주문 상품</h2>
							<div class="order-product-list">
							
								<c:if test="${not empty orderList}">
									<c:forEach var="cart" items="${orderList}">
										<input type="hidden" name="cartNo" value="${cart.cartNo}">
										<div class="order-product" data-price="${cart.prdPrice}" data-qty="${cart.cartQty}">
											<div class="order-img">
												<img src="<c:url value='/prd_images/${cart.prdImg}'/>" alt="${cart.prdName}">
											</div>

											<div class="order-product-info">
												<p class="order-product-name">${cart.prdName}</p>
												<p class="order-volume">70ml</p>
												<p class="order-qty">수량 ${cart.cartQty}개</p>
											</div>

											<div class="order-product-price">
												<fmt:formatNumber value="${cart.prdPrice * cart.cartQty}" pattern="#,###"/>원
											</div>
										</div>
									</c:forEach>
								</c:if>
								
								<c:if test="${not empty prd}">
									<input type="hidden" name="directPrdNo" value="${prd.prdNo}">
									<input type="hidden" name="directQty" value="${qty}">
									<div class="order-product" data-price="${prd.prdPrice}" data-qty="${qty}">
										<div class="order-img">
											<img src="<c:url value='/prd_images/${prd.prdImg}'/>" alt="${prd.prdName}">
										</div>
										
										<div class="order-product-info">
											<p class="order-product-name">${prd.prdName}</p>
											<p class="order-volume">70ml</p>
											<p class="order-qty">수량 ${qty}개</p>
										</div>

										<div class="order-product-price">
											<fmt:formatNumber value="${prd.prdPrice * qty}" pattern="#,###"/>원
										</div>
									</div>
								</c:if>
								
							</div>
						</div>

						<div class="order-section">
							<h2>주문자 정보</h2>
							<div class="form-table">
								<div class="form-row">
									<label>이름</label> 
									<input type="text" name="orderReceiver" value="${member.memName}">
								</div>

								<div class="form-row">
									<label>전화번호</label> 
									<input type="text" name="orderPh" value="${member.hp1}-${member.hp2}-${member.hp3}">
								</div>

								<div class="form-row">
									<label>우편번호</label>
									<div class="zip-group">
										<input type="text" name="orderZipCode" value="${member.memZipcode}" readonly>
										<button type="button" class="zip-btn">주소찾기</button>
									</div>
								</div>

								<div class="form-row">
									<label>주소</label>
									<div class="address-group">
										<input type="text" name="orderAddress1" value="${member.memAddress1}" readonly> 
										<input type="text" name="orderAddress2" value="${member.memAddress2}">
									</div>
								</div>
							</div>
						</div>

						<div class="order-section">
							<h2>결제 수단</h2>
							<div class="payment-list">
								<label class="payment-item"> 
									<input type="radio" name="orderPay" value="CARD" checked> 
									<span>신용 / 체크카드</span>
								</label> 
								<label class="payment-item"> 
									<input type="radio" name="orderPay" value="BANK"> 
									<span>무통장 입금</span>
								</label>
							</div>
						</div>
					</div>
					
					<div class="order-right">
						<div class="payment-summary">
							<h2>결제 정보</h2>
							<div class="summary-row">
								<span>상품 금액</span> <strong class="product-total"></strong>
							</div>

							<div class="summary-row">
								<span>배송비</span> <strong>무료</strong>
							</div>

							<div class="summary-total">
								<span>최종 결제금액</span> <strong class="final-price"></strong>
							</div>

							<button type="button" class="order-btn">주문하기</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />

</body>
</html>