<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<section class="hero">
    <div class="hero-inner">

        <div class="hero-image-box left-box">
            <img
                src="<c:url value='/image/banner1.jpg'/>"
                alt="향수 이미지"
                class="hero-image"
            >
        </div>

        <div
            class="hero-text"
            style="background-image: url('<c:url value="/image/mainbanner.jpg"/>');"
        >
            <div class="hero-overlay">

                <p class="hero-subtitle">
                    HOME FRAGRANCE · MOOD CURATION
                </p>

                <h1 class="hero-title">
                    Find your mood,
                    <br>
                    find your scent.
                </h1>

                <p class="hero-description">
                    오늘의 기분과 공간에 어울리는 향을 발견해보세요.
                    <br>
                    Scentory는 향을 제품이 아닌 무드로 제안합니다.
                </p>

                <a class="hero-button" href="/product/list">
                    향 둘러보기
                </a>

            </div>
        </div>

        <div class="hero-image-box right-box">
            <img
                src="<c:url value='/image/banner2.jpg'/>"
                alt="향수 이미지"
                class="hero-image"
            >
        </div>

    </div>
</section>