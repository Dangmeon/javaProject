<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품 등록</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/adminProductForm.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="<c:url value='/js/prdNoCheck.js'/>"></script>
</head>

<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="admin-product-form">
		<div class="admin-product-form-inner">
			<aside class="admin-menu">
				<h2>ADMIN</h2>
				<a href="<c:url value='/admin'/>"> 대시보드 </a> 
				<a href="<c:url value='/admin/product/list'/>"> 상품관리 </a>
			</aside>

			<div class="admin-form-content">
				<div class="admin-form-title">
					<h1>PRODUCT INSERT</h1>
					<p>새로운 상품을 등록합니다.</p>
				</div>

				<form action="<c:url value='/admin/product/insert'/>" method="post" class="product-form">
					<div class="form-row">
						<label>상품번호</label>
						<div class="prd-no-area">
							<div class="prd-no-wrap">
								<input type="text" id="prdNo" name="prdNo" placeholder="예: P013">
								<button type="button" class="prd-no-check">중복확인</button>
							</div>
							<span class="prd-no-tip"></span>
						</div>
					</div>

					<div class="form-row">
						<label>상품명</label> 
						<input type="text" name="prdName">
					</div>

					<div class="form-row">
						<label>가격</label> 
						<input type="number" name="prdPrice">
					</div>

					<div class="form-row">
						<label>재고</label> <input type="number" name="prdStock">
					</div>

					<div class="form-row">
						<label>이미지명</label> 
						<input type="text" name="prdImg" placeholder="예: 1013.jpg">
					</div>

					<div class="form-row">
						<label>분위기</label>
						<div class="mood-guide">Top / Middle / Base Note를 기준으로 자동 분류됩니다.</div>
					</div>

					<div class="form-row">
						<label>Top Note</label> <input type="text" name="prdTopNote">
					</div>

					<div class="form-row">
						<label>Middle Note</label> <input type="text" name="prdMiddleNote">
					</div>

					<div class="form-row">
						<label>Base Note</label> <input type="text" name="prdBaseNote">
					</div>

					<div class="form-row description-row">
						<label>상품 설명</label>
						<textarea name="prdDescript"></textarea>
					</div>

					<div class="form-buttons">
						<a href="<c:url value='/admin/product/list'/>"> 취소 </a>
						<button type="submit">상품 등록</button>
					</div>
				</form>
			</div>
		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />
</body>
</html>