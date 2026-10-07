<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>장바구니</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/cart.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<c:url value='/js/cartOption.js'/>"></script>
</head>

<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="cart">
		<div class="cart-inner">
			<div class="cart-title">
				<h1>장바구니</h1>
			</div>

			<form id="orderForm" action="<c:url value='/orderForm'/>"
				method="post">

				<c:if test="${empty cartList}">
					<div class="empty-cart">
						<p>장바구니에 담긴 상품이 없습니다.</p>

						<a href="<c:url value='/product/list'/>">쇼핑하러 가기</a>
					</div>
				</c:if>

				<c:if test="${not empty cartList}">
					<div class="cart-header">
						<div class="cart-check-group">
							<input type="checkbox" id="checkAll" checked>
							<button type="button" class="selected-delete-btn">선택삭제</button>
						</div>
						<div>상품정보</div>
						<div>수량</div>
						<div>금액</div>
						<div>삭제</div>
					</div>

					<div class="cart-list">
						<c:forEach var="cart" items="${cartList}">
							<div class="cart-item" data-cart-no="${cart.cartNo}"
								data-price="${cart.prdPrice}">
								<div class="cart-check">
									<input type="checkbox" class="item-check" name="cartNo"
										value="${cart.cartNo}" checked>
								</div>

								<div class="cart-product">
									<div class="cart-img">
										<a href="<c:url value='/product/detail/${cart.prdNo}'/>">
											<img src="<c:url value='/prd_images/${cart.prdImg}'/>"
											alt="${cart.prdName}">
										</a>
									</div>

									<div class="cart-info">
										<a href="<c:url value='/product/detail/${cart.prdNo}'/>"
											class="cart-name"> ${cart.prdName} </a>
										<p class="cart-volume">70ml</p>
									</div>
								</div>

								<div class="cart-qty">
									<button type="button" class="minus">-</button>
									<input type="text" class="qty" value="${cart.cartQty}" readonly>
									<button type="button" class="plus">+</button>
								</div>

								<div class="cart-price">
									<p class="item-price">
										<fmt:formatNumber value="${cart.prdPrice * cart.cartQty}"
											pattern="#,###"/>원
									</p>
								</div>

								<div class="cart-delete">
									<button type="button" class="delete-btn"
										data-cart-no="${cart.cartNo}">삭제</button>
								</div>
							</div>
						</c:forEach>
					</div>

					<div class="cart-total">
						<div class="total-title">총 주문금액</div>
						<div class="total-info">
							<div>
								<span>상품금액</span> <strong class="product-total"></strong>
							</div>
							<div>
								<span>배송비</span> <strong>무료</strong>
							</div>
							<div class="final-total">
								<span>최종결제금액</span> <strong class="total-price"></strong>
							</div>
						</div>
					</div>

					<div class="cart-buttons">
						<a href="<c:url value='/product/list'/>" class="continue-btn">쇼핑계속하기</a>
						<button type="button" class="selected-order-btn">선택상품 구매</button>
						<button type="button" class="all-order-btn">전체상품 구매</button>
					</div>
				</c:if>
			</form>
		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />

</body>
</html>