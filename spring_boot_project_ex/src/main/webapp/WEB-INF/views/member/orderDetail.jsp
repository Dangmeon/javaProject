<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>주문 상세 내역</title>
<c:import url="/WEB-INF/views/layout/head.jsp"/>
</head>

<body>

<div id="wrap">

    <c:import url="/WEB-INF/views/layout/top.jsp"/>

    <section>

        <h1 id="title">주문 상세 내역</h1>

        <h3>주문 정보</h3>

        <table border="1">
            <tr>
                <th>주문번호</th>
                <td>${order.ordNo}</td>
            </tr>

            <tr>
                <th>수령인</th>
                <td>${order.ordReceiver}</td>
            </tr>

            <tr>
                <th>연락처</th>
                <td>${order.ordRcvPhone}</td>
            </tr>

            <tr>
                <th>배송지</th>
                <td>
                    (${order.ordRcvZipcode})
                    ${order.ordRcvAddress1}
                    ${order.ordRcvAddress2}
                </td>
            </tr>

            <tr>
                <th>배송 메시지</th>
                <td>${order.ordRcvMsg}</td>
            </tr>

            <tr>
                <th>결제 방법</th>
                <td>${order.ordPay}</td>
            </tr>
        </table>

        <br>

        <h3>주문 상품</h3>

        <table border="1">
            <tr>
                <th>상품번호</th>
                <th>사진</th>
                <th>상품명</th>
                <th>가격</th>
                <th>수량</th>
                <th>금액</th>
            </tr>

            <c:forEach var="prd" items="${productList}">
                <tr>
                    <td>${prd.prdNo}</td>

                    <td>
                        <img src="<c:url value='/prd_images/${prd.prdImg}'/>"
                             width="50">
                    </td>

                    <td>${prd.prdName}</td>

                    <td>${prd.prdPrice}</td>

                    <td>${prd.ordQty}</td>

                    <td>${prd.prdPrice * prd.ordQty}</td>
                </tr>
            </c:forEach>
        </table>

        <br>

        <a href="<c:url value='/member/orderList'/>">
            주문내역 목록
        </a>

    </section>

    <c:import url="/WEB-INF/views/layout/bottom.jsp"/>

</div>

</body>
</html>