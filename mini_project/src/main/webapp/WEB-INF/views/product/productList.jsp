<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품 전체</title>
<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/list.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

</head>
<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="all">
		<div class="all-inner">

			<c:choose>
				<c:when test="${not empty keyword}">
					<div class="all-text">"${keyword}" 검색 결과</div>
				</c:when>
				
				<c:otherwise>
					<div class="all-text">ALL PRODUCTS</div>
				</c:otherwise>
			</c:choose>
			
			<div class="all-card">

				<c:forEach var="prd" items="${prdList}">
					<div class="main-card">

						<a href="<c:url value='/product/detail/${prd.prdNo}'/>" class="card-item">

							<div class="prd-box">
								<img src="<c:url value='/prd_images/${prd.prdImg}'/>" alt="${prd.prdName}" class="main-image">
							</div>

							<div class="product-info">
								<h3 class="prd-name">${prd.prdName}</h3>
								<p class="prd-note">${prd.prdTopNote}</p>
								<p class="product-mood">${prd.prdMood}</p>
								<strong class="prd-price">${prd.prdPrice}원</strong>
							</div>
						</a>
					</div>
				</c:forEach>
			</div>
		</div>
	</section>

	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />
</body>
</html>