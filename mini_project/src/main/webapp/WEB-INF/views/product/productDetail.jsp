<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/detail.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<c:url value='/js/addCart.js'/>"></script>
<script src="<c:url value='/js/qty.js'/>"></script>

</head>
<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />
	<section class="detail">
		<div class="detail-inner">
			<div class="detail-img">
				<img alt="${dto.prdName}" src="<c:url value='/prd_images/${dto.prdImg}'/>" class="detail-image">
			</div>

			<div class="detail-info-group">
				<p class="detail-mood">${dto.prdMood}</p>
				<h1 class="detail-name">${dto.prdName}</h1>
				<p class="detail-desc">${dto.prdDescript}</p>

				<div class="detail-notes">
					<p>
						<span>Top notes</span> : ${dto.prdTopNote}
					</p>
					<p>
						<span>Middle notes</span> : ${dto.prdMiddleNote}
					</p>
					<p>
						<span>Base notes</span> : ${dto.prdBaseNote}
					</p>
				</div>

				<div class="detail-price">
					<fmt:formatNumber value="${dto.prdPrice}" pattern="#,###" />
					원
				</div>
				<p class="delivery">배송비 무료</p>

				<div class="detail-option">
					<label for="volume">용량</label> <select id="volume" name="volume">
						<option value="70">70ml</option>
					</select>
				</div>

				<div class="detail-qty">
					<div class="selected-name">${dto.prdName} 70ml</div>

					<div class="qty-control">
						<button type="button" class="minus">-</button>

						<input type="text" id="qty" value="1" readonly>

						<button type="button" class="plus">+</button>
					</div>

					<div class="selected-price" data-price="${dto.prdPrice}">
						<fmt:formatNumber value="${dto.prdPrice}" pattern="#,###"/>원
					</div>
				</div>

				<div class="detail-total">
					<span>총 상품 금액</span>

					<p class="total-price">
						<fmt:formatNumber value="${dto.prdPrice}" pattern="#,###"/>원
					</p>
				</div>

				<div class="select-option">
					<button type="button" class="cart-btn" data-prd-no="${dto.prdNo}">장바구니</button>
					<button type="button" class="buy-btn" data-prd-no="${dto.prdNo}">구매하기</button>
				</div>
			</div>
		</div>
	</section>

	<div class="cart-modal" id="cartModal">
		<div class="cart-modal-box">
			<p class="cart-modal-message"></p>
			<div class="cart-modal-buttons">
				<button type="button" class="modal-close">계속 쇼핑</button>
				<button type="button" class="modal-cart">장바구니 보기</button>
			</div>
		</div>
	</div>
	
	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />
</body>
</html>