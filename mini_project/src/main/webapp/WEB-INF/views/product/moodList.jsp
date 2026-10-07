<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="<c:url value='/css/common.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Header.css'/>">
<link rel="stylesheet" href="<c:url value='/css/mood.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">

</head>
<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />

	<section class="mood">
		<div class="mood-inner">
			<div>
				<div class="mood-category">
					<a href="<c:url value='/product/mood?type=REST'/>"
						class="${selectedMood == 'REST' ? 'active' : ''}"> REST </a> 
					<a href="<c:url value='/product/mood?type=FOCUS'/>"
						class="${selectedMood == 'FOCUS' ? 'active' : ''}"> FOCUS </a> 
					<a href="<c:url value='/product/mood?type=COZY'/>"
						class="${selectedMood == 'COZY' ? 'active' : ''}"> COZY </a> 
					<a href="<c:url value='/product/mood?type=REFRESH'/>"
						class="${selectedMood == 'REFRESH' ? 'active' : ''}"> REFRESH
					</a>

				</div>
			</div>

			<div class="mood-card">

				<c:forEach var="prd" items="${prdList}">
					<div class="main-mood-card">

						<a href="<c:url value='/product/detail/${prd.prdNo}'/>"
							class="card-item">

							<div class="prd-box">
								<img src="<c:url value='/prd_images/${prd.prdImg}'/>"
									alt="${prd.prdName}" class="main-mood-image">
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