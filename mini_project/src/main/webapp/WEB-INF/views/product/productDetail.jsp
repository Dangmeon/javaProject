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
<link rel="stylesheet" href="<c:url value='/css/detail.css'/>">
<link rel="stylesheet" href="<c:url value='/css/Footer.css'/>">
</head>
<body>
	<jsp:include page="/WEB-INF/views/layouts/header.jsp" />
	<section class="detail">
		<div class="detail-inner">
			<div class="detail-img">
				<img alt="${dto.prdName}" src="<c:url value='/prd_images/${dto.prdImg}'/>" class="detail-image">
			</div>
			
			<div class="detail-info-group">
				<p class="detail-mood">${dto.prdMood}</p>
           		<h1 class="detail-name">${dto.prdName}</h1>
				<p class="detail-desc">${dto.prdDescript}</p>
				
				<div class="detail-notes">
                	<p><span>Top notes</span> : ${dto.prdTopNote}</p>	
                	<p><span>Middle notes</span> : ${dto.prdMiddleNote}</p>
                	<p><span>Base notes</span> : ${dto.prdBaseNote}</p>
            	</div>
            	
            	<div class="detail-price">${dto.prdPrice}원</div>
            	<p>배송비 무료</p>
            	
            	<div class="detail-option">
            		<label for="volume">용량</label>
            		<select id="volume" name="volume">
            			<option value="50">70ml</option>
            		</select>
            	</div>

				<div class="detail-qty">
					<div class="selected-name">${dto.prdName} 70ml</div>

					<div class="qty-control">
						<button type="button" class="minus">-</button>

						<input type="text" id="qty" value="1" readonly>

						<button type="button" class="plus">+</button>
					</div>

					<div class="selected-price" data-price="${dto.prdPrice}">
						${dto.prdPrice}원</div>
				</div>
				
				<div class="detail-total">
					<span>총 상품 금액</span>
					
					<p class="total-price">${dto.prdPrice}원</p>
				</div>
			</div>
		
		</div>
	</section>
	<jsp:include page="/WEB-INF/views/layouts/footer.jsp" />
</body>
</html>