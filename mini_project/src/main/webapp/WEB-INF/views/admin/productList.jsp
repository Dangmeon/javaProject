<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품 관리</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/adminProduct.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<c:url value='/js/productList.js'/>"></script>
</head>

<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="admin-product">
		<div class="admin-product-inner">
			<aside class="admin-menu">
				<h2>ADMIN</h2>
				<a href="<c:url value='/admin'/>">대시보드</a> 
				<a href="<c:url value='/admin/product/list'/>">상품관리</a>
			</aside>

			<div class="admin-product-content">
				<div class="admin-product-title">
					<div>
						<h1>PRODUCT MANAGEMENT</h1>
						<p>등록된 상품을 관리할 수 있습니다.</p>
					</div>
					
					<a href="<c:url value='/admin/product/insertForm'/>" class="product-insert-btn">상품 등록</a>
				</div>

				<div class="product-table">
					<div class="product-table-header">
						<div>상품번호</div>
						<div>이미지</div>
						<div>상품명</div>
						<div>가격</div>
						<div>재고</div>
						<div>분위기</div>
						<div>관리</div>
					</div>

					<c:forEach var="product" items="${productList}">
						<div class="product-table-row">
							<div>${product.prdNo}</div>
							<div class="admin-product-img">
								<img src="<c:url value='/prd_images/${product.prdImg}'/>" alt="${product.prdName}">
							</div>

							<div class="product-name">${product.prdName}</div>

							<div>
								<fmt:formatNumber value="${product.prdPrice}" pattern="#,###"/>원
							</div>

							<div>${product.prdStock}</div>

							<div>${product.prdMood}</div>

							<div class="product-manage-btns">
								<a href="<c:url value='/admin/product/updateForm/${product.prdNo}'/>">수정</a>
								<button type="button" class="product-delete-btn" data-prd-no="${product.prdNo}">삭제</button>
							</div>
						</div>
					</c:forEach>
				</div>
			</div>
		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp"/>
</body>
</html>