<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<section class="main">
	<div class="main-inner">

		<div class="text">
			<div class="text-group">
				<p class="main-sub">BEST SELLER</p>
				<p class="main-title">가장 사랑받는 향</p>
			</div>

			<a href="<c:url value='/product/list'/>" class="all-list"> 전체보기 →
			</a>
		</div>

		<div class="main-card">
			<c:forEach var="prd" items="${prdList}" begin="0" end="4">
				<a href="<c:url value='/product/detail/${prd.prdNo}'/>"
					class="card-item">

					<div class="prd-box">
						<img src="<c:url value='/prd_images/${prd.prdImg}'/>"
							alt="${prd.prdName}" class="main-image">
					</div>

					<div class="product-info">
						<h3 class="prd-name">${prd.prdName}</h3>
						<p class="prd-note">${prd.prdTopNote}</p>
						<p class="product-mood">${prd.prdMood}</p>
						<strong class="prd-price">${prd.prdPrice}원</strong>
					</div>
				</a>
			</c:forEach>
		</div>
	</div>
</section>