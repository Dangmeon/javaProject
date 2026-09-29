<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>주문내역</title>
<c:import url="/WEB-INF/views/layout/head.jsp"/>
</head>

<body>

<div id="wrap">

    <c:import url="/WEB-INF/views/layout/top.jsp"/>

    <section>

        <h1 id="title">주문 내역</h1>

        <table border="1">
            <tr>
                <th>주문번호</th>
                <th>수령인</th>
                <th>결제방법</th>
                <th>주문내역</th>
            </tr>

            <c:forEach var="ord" items="${ordList}">
                <tr>
                    <td>${ord.ordNo}</td>
                    <td>${ord.memName}</td>
                    <td>${ord.ordPay}</td>
                    <td>
                        <a href="<c:url value='/member/orderDetail/${ord.ordNo}'/>">
                            상세보기
                        </a>
                    </td>
                </tr>
            </c:forEach>

        </table>

    </section>

    <c:import url="/WEB-INF/views/layout/bottom.jsp"/>

</div>

</body>
</html>