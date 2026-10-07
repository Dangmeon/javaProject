<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>  

<section class="category">
    <div class="category-inner">

        <!-- 왼쪽 큰 이미지 -->
        <div class="category-main">
            <img
                src="<c:url value='/image/woman.jpg'/>"
                alt="Mood"
                class="category-main-image"
            >
        </div>

        <!-- 오른쪽 -->
        <div class="category-right">

            <div class="category-text">
                <p class="category-title">
                    지금 필요한 분위기로 향을 골라보세요.
                </p>

                <p class="category-sub">
                    제품 종류보다 먼저,
                    내가 원하는 기분에서 시작하는 향 선택.
                </p>
            </div>

            <!-- 2 x 2 -->
            <div class="category-card">

                <a href="/product/mood?type=REST" class="category-item">
                    <img
                        src="<c:url value='/prd_images/rest.jpg'/>"
                        alt="REST"
                        class="category-image"
                    >

                    <div class="category-overlay">
                        <p class="mood-name">REST</p>
                        <p class="mood-ds">
                            편안한 휴식을 위한 향
                        </p>
                    </div>
                </a>

                <a href="/product/mood?type=FOCUS" class="category-item">
                    <img
                        src="<c:url value='/prd_images/focus1.jpg'/>"
                        alt="FOCUS"
                        class="category-image"
                    >

                    <div class="category-overlay">
                        <p class="mood-name">FOCUS</p>
                        <p class="mood-ds">
                            집중이 필요한 순간의 향
                        </p>
                    </div>
                </a>

                <a href="/product/mood?type=COZY" class="category-item">
                    <img
                        src="<c:url value='/prd_images/cozy.jpg'/>"
                        alt="COZY"
                        class="category-image"
                    >

                    <div class="category-overlay">
                        <p class="mood-name">COZY</p>
                        <p class="mood-ds">
                            포근한 공간을 위한 향
                        </p>
                    </div>
                </a>

                <a href="/product/mood?type=REFRESH" class="category-item">
                    <img
                        src="<c:url value='/prd_images/refresh.jpg'/>"
                        alt="REFRESH"
                        class="category-image"
                    >

                    <div class="category-overlay">
                        <p class="mood-name">REFRESH</p>
                        <p class="mood-ds">
                            산뜻한 기분전환을 위한 향
                        </p>
                    </div>
                </a>

            </div>

        </div>

    </div>
</section>