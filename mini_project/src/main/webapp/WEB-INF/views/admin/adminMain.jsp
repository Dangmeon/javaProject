<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>관리자 메인페이지</title>

<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/adminMain.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">
</head>
<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="admin">
		<div class="admin-inner">
			<aside class="admin-menu">
				<h2>ADMIN</h2>
				<a href="<c:url value='/admin'/>"> 대시보드 </a> 
				<a href="<c:url value='/admin/product/list'/>"> 상품관리 </a>
			</aside>

			<div class="admin-content">
				<div class="admin-title">
					<h1>ADMIN DASHBOARD</h1>
					<p>SCENTORY 관리자 페이지입니다.</p>
				</div>
				
				<div class="admin-summary">
					<div class="summary-card">
						<span>PRODUCT</span> <strong>-</strong>
						<p>등록 상품</p>
					</div>
					<div class="summary-card">
						<span>MEMBER</span> <strong>-</strong>
						<p>회원 관리</p>
					</div>
					
					<div class="summary-card">
						<span>ORDER</span> <strong>-</strong>
						<p>주문 관리</p>
					</div>
				</div>

				<div class="admin-shortcut">
					<div>
						<h2>상품 관리</h2>
						<p>상품 등록, 수정, 삭제를 관리할 수 있습니다.</p>
					</div>
					<a href="<c:url value='/admin/product/list'/>"> 상품 관리 바로가기 </a>
				</div>
			</div>
		</div>
	</section>
	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />
</body>
</html>