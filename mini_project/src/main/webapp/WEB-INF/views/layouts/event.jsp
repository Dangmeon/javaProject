<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<section class="event">
	<div class="event-banner">

		<div class="event-text">
			<p class="event-title">오늘의 추천 MOOD를 만나보세요.</p>
			<p class="event-description">REFRESH</p>
			<a class="event-btn" href="/product/mood?type=REFRESH">둘러보기</a>
		</div>

		<div class="event-image-box">
			<img src="<c:url value='/image/event.jpg'/>" alt="이벤트 이미지" class="event-image">
		</div>

	</div>
</section>
