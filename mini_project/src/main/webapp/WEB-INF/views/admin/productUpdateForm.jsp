<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품 수정</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/adminProductForm.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

</head>

<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="admin-product-form">
		<div class="admin-product-form-inner">

			<aside class="admin-menu">
				<h2>ADMIN</h2>
				<a href="<c:url value='/admin'/>">대시보드</a> 
				<a href="<c:url value='/admin/product/list'/>">상품관리</a>
			</aside>

			<div class="admin-form-content">
				<div class="admin-form-title">
					<h1>PRODUCT UPDATE</h1>
					<p>상품 정보를 수정합니다.</p>
				</div>

				<form action="<c:url value='/admin/product/update'/>" method="post" class="product-form">

					<div class="form-row">
						<label>상품번호</label> <input type="text" name="prdNo" value="${product.prdNo}" readonly>
					</div>

					<div class="form-row">
						<label>상품명</label> <input type="text" name="prdName" value="${product.prdName}">
					</div>
					
					<div class="form-row">
						<label>가격</label> <input type="number" name="prdPrice" value="${product.prdPrice}">
					</div>

					<div class="form-row">
						<label>재고</label> <input type="number" name="prdStock" value="${product.prdStock}">
					</div>
					
					<div class="form-row">
						<label>이미지명</label> <input type="text" name="prdImg" value="${product.prdImg}">
					</div>

					<div class="form-row">
						<label>Top Note</label> <input type="text" name="prdTopNote" value="${product.prdTopNote}">
					</div>

					<div class="form-row">
						<label>Middle Note</label> <input type="text" name="prdMiddleNote" value="${product.prdMiddleNote}">
					</div>

					<div class="form-row">
						<label>Base Note</label> <input type="text" name="prdBaseNote" value="${product.prdBaseNote}">
					</div>

					<div class="form-row">
						<label>분위기</label>
						<div class="mood-guide">향 노트를 기준으로 수정 시 자동 계산됩니다. 현재 분위기 : ${product.prdMood}</div>
					</div>

					<div class="form-row description-row">
						<label>상품 설명</label>
						<textarea name="prdDescript">${product.prdDescript}</textarea>
					</div>

					<div class="form-buttons">
						<a href="<c:url value='/admin/product/list'/>"> 취소 </a>
						<button type="submit">수정 완료</button>
					</div>
				</form>
			</div>
		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />
</body>

</html>