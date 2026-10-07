<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<header class="header">
    <div class="header-inner">

        <span class="logo">
            <a href="/">SCENTORY</a>
        </span>

        <nav class="nav">
            <a href="/product/list">SHOP</a>
            <a href="/product/mood">MOOD</a>
            <a href="/product/cart/list">CART</a>
        </nav>

		<div class="header-menu">
			<form action="<c:url value='/product/search'/>" method="get"
				class="header-search">
				<input type="text" name="keyword" placeholder="향을 검색해보세요."
					class="header-search-input">
				<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 30 30"
					class="search-icon">
        			<path d="M 13 3 C 7.4889971 3 3 7.4889971 3 13 C 3 18.511003 7.4889971 23 13 23 C 15.396508 23 17.597385 22.148986 19.322266 20.736328 L 25.292969 26.707031 A 1.0001 1.0001 0 1 0 26.707031 25.292969 L 20.736328 19.322266 C 22.148986 17.597385 23 15.396508 23 13 C 23 7.4889971 18.511003 3 13 3 z M 13 5 C 17.430123 5 21 8.5698774 21 13 C 21 17.430123 17.430123 21 13 21 C 8.5698774 21 5 17.430123 5 13 C 5 8.5698774 8.5698774 5 13 5 z"></path>
    			</svg>
			</form>
			<c:choose>
				<c:when test="${empty sessionScope.sid}">
					<div class="guest-menu">
						<a href="<c:url value='/member/loginForm'/>">LOGIN</a> <a
							href="<c:url value='/member/joinForm'/>">JOIN</a>
					</div>
				</c:when>
				<c:otherwise>
					<div class="user-menu">
						<a href="<c:url value='/member/myPage'/>">MY</a> <a
							href="<c:url value='/member/logout'/>">LOGOUT</a>
					</div>
				</c:otherwise>
			</c:choose>
		</div>

	</div>
</header>